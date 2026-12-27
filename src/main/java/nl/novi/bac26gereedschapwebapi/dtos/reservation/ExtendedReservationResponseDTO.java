package nl.novi.bac26gereedschapwebapi.dtos.reservation;

import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolResponseDTO;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ExtendedReservationResponseDTO extends ReservationResponseDTO{

    private Set<ToolResponseDTO> tools = new HashSet<>();
    //private UserProfileResponseDTO user;


    public ExtendedReservationResponseDTO(long id, LocalDate reservationDate, int loanPeriod, ReservationStatus status, Set<ToolResponseDTO> tools) {
        super(id, reservationDate, loanPeriod, status);
        this.tools = tools;
    }

    public ExtendedReservationResponseDTO() {

    }

    public Set<ToolResponseDTO> getTools() {
        return tools;
    }

    public void setTools(Set<ToolResponseDTO> tools) {
        this.tools = tools;
    }
}
