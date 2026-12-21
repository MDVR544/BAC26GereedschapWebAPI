package nl.novi.bac26gereedschapwebapi.dtos.tool;

import nl.novi.bac26gereedschapwebapi.Enums.ToolType;

public record ToolRequestDTO(

        ToolType toolType,
        String name
        ) {
}
