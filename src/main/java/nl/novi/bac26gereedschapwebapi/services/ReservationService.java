package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.Activity;
import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.exceptions.InvalidStatusException;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;
import nl.novi.bac26gereedschapwebapi.mappers.ReservationDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.ReservationRepository;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationDTOMapper reservationDTOMapper;
    private final ToolRepository toolRepository;
    private final ActivityLogService activityLogService;

    public ReservationService(ReservationRepository reservationRepository, ReservationDTOMapper reservationDTOMapper, ToolRepository toolRepository, ActivityLogService activityLogService) {
        this.reservationRepository = reservationRepository;
        this.reservationDTOMapper = reservationDTOMapper;
        this.toolRepository = toolRepository;
        this.activityLogService = activityLogService;
    }

    public List<ReservationResponseDTO> findAllReservations() {
        return reservationDTOMapper.mapToDto(reservationRepository.findAll());
    }

    public ReservationResponseDTO findReservationById(Long id)  {
        ReservationEntity reservationEntity = getReservationEntity(id);
        return reservationDTOMapper.mapToDto(reservationEntity);
    }

    @Transactional
    public ReservationResponseDTO createReservation(ReservationRequestDTO reservationDTO) {
        ReservationEntity newReservation = reservationDTOMapper.mapToEntity(reservationDTO);

        Set<ToolEntity> newTools = assignToolsToReservation(reservationDTO.toolIds());

        newReservation.setTools(newTools);

        validateReservationDates(newReservation);

        newReservation = reservationRepository.save(newReservation);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.CREATED_RESERVATION,
                        null,
                         newReservation.getId(),
                        null,
                        null
                )
        );

        return reservationDTOMapper.mapToDto(newReservation);
    }

    @Transactional
    public ReservationResponseDTO updateReservation(Long id, ReservationRequestDTO reservationInput) {
        ReservationEntity existingReservation = getReservationEntity(id);

        validateReservationStatus(existingReservation);

        Set<ToolEntity> newTools = assignToolsToReservation(reservationInput.toolIds());

        existingReservation.setReservationDate(reservationInput.reservationDate());
        existingReservation.setLoanPeriod(reservationInput.loanPeriod());
        existingReservation.setTools(newTools);

        validateReservationDates(existingReservation);

        existingReservation.setStatus(ReservationStatus.PENDING);
        existingReservation = reservationRepository.save(existingReservation);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.UPDATED_RESERVATION,
                        null,
                        existingReservation.getId(),
                        null,
                        null
                )
        );

        return reservationDTOMapper.mapToDto(existingReservation);
    }

    @Transactional
    public void deleteReservation(Long id) {
        ReservationEntity existingReservation = getReservationEntity(id);

        if(existingReservation.getStatus() == ReservationStatus.CONVERTED ||
                existingReservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidStatusException("A cancelled or converted reservation cannot be cancelled");
        }
        existingReservation.setStatus(ReservationStatus.CANCELLED);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.CANCELLED_RESERVATION,
                        null,
                        existingReservation.getId(),
                        null,
                        null
                )
        );
    }

    private ReservationEntity getReservationEntity(Long id) {
        ReservationEntity existingReservation = reservationRepository.findById(id).
                orElseThrow(() -> new RecordNotFoundException("Reservation " + id + " not found"));
        return existingReservation;
    }

    private void validateReservationStatus(ReservationEntity reservation) {
        if(reservation.getStatus() == ReservationStatus.CONVERTED ||
                reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidStatusException("A cancelled or converted reservation cannot be updated");
        }
    }

    private void validateReservationDates(ReservationEntity reservation) {
        LocalDate beginDate = reservation.getReservationDate();
        LocalDate endDate = reservation.getReservationDate().plusDays(reservation.getLoanPeriod());

        Set<ToolEntity> tools = reservation.getTools();

        for(ToolEntity tool : tools) {
            if (tool.getToolStatus() == ToolStatus.UNDER_MAINTENANCE ||
                    tool.getToolStatus() == ToolStatus.OUT_OF_ORDER) {
                throw new InvalidStatusException("One or more requested tools are not available or under maintenance");
            }

            for (ReservationEntity existingReservation : tool.getReservations()) {

                if(existingReservation.getStatus() == ReservationStatus.CANCELLED ||
                        (existingReservation.getId().equals(reservation.getId()))) {
                    continue;
                }

                LocalDate existingBeginDate = existingReservation.getReservationDate();
                LocalDate existingEndDate = existingReservation.getReservationDate().plusDays(existingReservation.getLoanPeriod());

                if(!beginDate.isAfter(existingEndDate) && !endDate.isBefore(existingBeginDate)) {
                    throw new InvalidStatusException("one or more requested tools are not available for these dates");
                }
            }
        }
    }

    private Set<ToolEntity> assignToolsToReservation(Set<Long> toolIds) {
        List<ToolEntity> tools = toolRepository.findAllById(toolIds);

        if (tools.size() != toolIds.size()) {
            throw new RecordNotFoundException("One or more requested tools were not found");
        }

        return new HashSet<>(tools);
    }
}
