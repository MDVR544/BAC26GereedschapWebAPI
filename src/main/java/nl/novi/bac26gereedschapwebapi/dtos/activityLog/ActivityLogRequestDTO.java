package nl.novi.bac26gereedschapwebapi.dtos.activityLog;

import jakarta.validation.constraints.NotNull;
import nl.novi.bac26gereedschapwebapi.Enums.Activity;

public record ActivityLogRequestDTO(

        @NotNull
        Activity activity,
        Long toolId,
        Long reservationId,
        Long userId,
        Long repairId
) {
}
