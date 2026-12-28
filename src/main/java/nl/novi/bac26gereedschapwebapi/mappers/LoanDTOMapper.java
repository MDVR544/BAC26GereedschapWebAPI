package nl.novi.bac26gereedschapwebapi.mappers;

import nl.novi.bac26gereedschapwebapi.dtos.loan.LoanResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.LoanEntity;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class LoanDTOMapper  {

    public LoanResponseDTO mapToDto(LoanEntity loan) {
        return new LoanResponseDTO(
                loan.getId(),
                loan.getLoanDate(),
                loan.getReturnDate());
    }

    public List<LoanResponseDTO> mapToDto(List<LoanEntity> loans) {
        return loans.stream().map(this::mapToDto).toList();
    }

    public LoanEntity mapToEntity(ReservationEntity reservationEntity) {
        LoanEntity l = new LoanEntity();

        l.setLoanDate(LocalDate.now());
        l.setReturnDate(reservationEntity.getReservationDate().plusDays(reservationEntity.getLoanPeriod()));
        l.setReservation(reservationEntity);

        return l;
    }
}
