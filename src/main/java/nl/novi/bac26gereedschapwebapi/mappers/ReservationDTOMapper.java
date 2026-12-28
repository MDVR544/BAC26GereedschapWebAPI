package nl.novi.bac26gereedschapwebapi.mappers;

import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReservationDTOMapper implements DTOMapper<ReservationResponseDTO, ReservationRequestDTO, ReservationEntity> {

    @Override
    public ReservationResponseDTO mapToDto(ReservationEntity reservation) {
        return mapToDto(reservation, new ReservationResponseDTO());
    }

    public <D extends ReservationResponseDTO> D mapToDto(ReservationEntity reservation, D target) {
                target.setId(reservation.getId());
                target.setReservationDate(reservation.getReservationDate());
                target.setLoanPeriod(reservation.getLoanPeriod());
                target.setStatus(reservation.getStatus());

                return target;
    }

    @Override
    public List<ReservationResponseDTO> mapToDto(List<ReservationEntity> reservations) {
        return reservations.stream().map(this::mapToDto).toList();
    }

    @Override
    public ReservationEntity mapToEntity(ReservationRequestDTO reservationRequestDTO) {
        ReservationEntity r = new ReservationEntity();

        r.setReservationDate(reservationRequestDTO.reservationDate());
        r.setLoanPeriod(reservationRequestDTO.loanPeriod());
        return r;

    }
}
