package nl.novi.bac26gereedschapwebapi.mappers;


import nl.novi.bac26gereedschapwebapi.dtos.reservation.ExtendedReservationResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import org.springframework.stereotype.Component;

@Component
public class ExtendedReservationDTOMapper extends ReservationDTOMapper {

    private final ToolDTOMapper toolDTOMapper;

    public ExtendedReservationDTOMapper(ToolDTOMapper toolDTOMapper) {
        this.toolDTOMapper = toolDTOMapper;
    }

    @Override
    public ExtendedReservationResponseDTO mapToDto(ReservationEntity reservation) {
        ExtendedReservationResponseDTO r = (ExtendedReservationResponseDTO) super.mapToDto(reservation);
        r.setTools(toolDTOMapper.mapToDto(reservation.getTools()));

        return r;

    }
}
