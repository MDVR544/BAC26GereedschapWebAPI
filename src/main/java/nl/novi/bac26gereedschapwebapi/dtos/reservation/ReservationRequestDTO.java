package nl.novi.bac26gereedschapwebapi.dtos.reservation;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Set;

public record ReservationRequestDTO(

        @NotNull(message = "loan period cannot be empty")
        @Future(message = "Date cannot be in the present")
        LocalDate reservationDate,

        @NotNull(message = "loan period cannot be empty")
        @Positive( message = "Loan period must be larger than zero")
        @Max(value = 90, message = "Loan period cannot be longer than three months")
        Integer loanPeriod,

        @NotEmpty(message = "Minimum of one Tool type is required")
        Set<Long> toolIds
) {
}
