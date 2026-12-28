package nl.novi.bac26gereedschapwebapi.dtos.loan;

import jakarta.validation.constraints.NotNull;

public record LoanRequestDTO(

    @NotNull(message = "reservationId is required")
    Long reservationId

) {
}
