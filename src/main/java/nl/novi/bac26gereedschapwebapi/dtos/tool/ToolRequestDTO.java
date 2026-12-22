package nl.novi.bac26gereedschapwebapi.dtos.tool;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import nl.novi.bac26gereedschapwebapi.Enums.ToolType;

public record ToolRequestDTO(

        @NotNull(message = "Tool type is required. Valid input is POWER_TOOLS, HAND_TOOLS, MEASUREMENT_TOOLS")
        ToolType toolType,

        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters long")
        String name
        ) {
}
