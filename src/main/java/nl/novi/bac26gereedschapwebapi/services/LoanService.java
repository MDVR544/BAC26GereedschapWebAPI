package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.Activity;
import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.loan.LoanRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.loan.LoanResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.LoanEntity;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.exceptions.InvalidStatusException;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;
import nl.novi.bac26gereedschapwebapi.mappers.LoanDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.LoanRepository;
import nl.novi.bac26gereedschapwebapi.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final LoanDTOMapper loanDTOMapper;
    private final ReservationRepository reservationRepository;
    private final ActivityLogService activityLogService;

    public LoanService(LoanRepository loanRepository, LoanDTOMapper loanDTOMapper, ReservationRepository reservationRepository, ActivityLogService activityLogService) {
        this.loanRepository = loanRepository;
        this.loanDTOMapper = loanDTOMapper;
        this.reservationRepository = reservationRepository;
        this.activityLogService = activityLogService;
    }

    public List<LoanResponseDTO> findAllLoans() {
        return loanDTOMapper.mapToDto(loanRepository.findAll());
    }

    public LoanResponseDTO findLoanById(Long id) {
        LoanEntity loanEntity = getLoanEntity(id);
        return loanDTOMapper.mapToDto(loanEntity);
    }

    @Transactional
    public LoanResponseDTO createLoan(LoanRequestDTO loanRequestDTO){
        ReservationEntity reservation = getReservationEntity(loanRequestDTO.reservationId());

        validateReservationToLoan(reservation);

        LoanEntity newLoan = loanDTOMapper.mapToEntity(reservation);

        newLoan = loanRepository.save(newLoan);

        for (ToolEntity tool : reservation.getTools()) {
            tool.setToolStatus(ToolStatus.ON_LOAN);

            activityLogService.createActivityLog(new ActivityLogRequestDTO(
                            Activity.LOANED_TOOL,
                            tool.getId(),
                            reservation.getId(),
                            null,
                            null
                    )
            );
        }

        reservation.setStatus(ReservationStatus.CONVERTED);
        reservation.setLoan(newLoan);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.CONVERTED_RESERVATION,
                        null,
                        reservation.getId(),
                        null,
                        null
                )
        );
        return loanDTOMapper.mapToDto(newLoan);

    }

    @Transactional
    public LoanResponseDTO updateLoan(LoanRequestDTO loanRequestDTO) {
        ReservationEntity reservation = getReservationEntity(loanRequestDTO.reservationId());

        LoanEntity loan = reservation.getLoan();

        if (loan == null) {
            throw new RecordNotFoundException("No loan found for this reservation");
        }

        loan.setReturnDate(LocalDate.now());

        for (ToolEntity tool : reservation.getTools()) {
            tool.setToolStatus(ToolStatus.AVAILABLE);

            activityLogService.createActivityLog(new ActivityLogRequestDTO(
                            Activity.RETURNED_FROM_LOAN,
                            tool.getId(),
                            reservation.getId(),
                            null,
                            null
                    )
            );
        }

        return loanDTOMapper.mapToDto(loan);
    }

private void validateReservationToLoan(ReservationEntity reservation) {
    if (reservation.getStatus() != ReservationStatus.CONFIRMED) {
        throw new InvalidStatusException("Only confirmed reservations can be converted to a loan");
    }

    if (reservation.getLoan() != null) {
        throw new InvalidStatusException("This reservation already has a loan");
    }
}

    private LoanEntity getLoanEntity(Long id) {
        LoanEntity existingLoanEntity = loanRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Loan " + id +" not found"));
        return existingLoanEntity;
    }

    private ReservationEntity getReservationEntity(Long id) {
        ReservationEntity existingReservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Reservation " + id +" not found"));
        return existingReservation;
    }
}
