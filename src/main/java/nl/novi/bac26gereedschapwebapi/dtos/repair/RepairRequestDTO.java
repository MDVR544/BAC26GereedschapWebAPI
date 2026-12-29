package nl.novi.bac26gereedschapwebapi.dtos.repair;

import jakarta.validation.constraints.*;
import nl.novi.bac26gereedschapwebapi.Enums.RepairType;

import java.time.LocalDate;

public record RepairRequestDTO(

        @NotNull(message = "Repair type cannot be empty")
        RepairType repairType,

        @NotNull(message = "Price cannot be empty")
        @Positive( message = "Price must be larger than zero")
        Double price,

        @FutureOrPresent(message = "Date cannot be in the past")
        @NotNull(message = "Send date cannot be empty")
        LocalDate sendDate,

        @Future(message = "Date cannot be in the past")
        LocalDate returnDate,

        @NotNull(message = "Must select a tool for repair")
        Long toolId

) {
}
