package nl.novi.bac26gereedschapwebapi.mappers;

import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ToolDTOMapper implements DTOMapper<ToolResponseDTO, ToolRequestDTO, ToolEntity> {

    @Override
    public ToolResponseDTO mapToDto(ToolEntity tool) {
        return new ToolResponseDTO(
                tool.getId(),
                tool.getToolType(),
                tool.getName(),
                tool.getToolStatus());
    }

    @Override
    public List<ToolResponseDTO> mapToDto(List<ToolEntity> tools) {
        return tools.stream().map(this::mapToDto).toList();
    }

    @Override
    public ToolEntity mapToEntity(ToolRequestDTO toolRequestDTO) {
        ToolEntity t = new ToolEntity();

        t.setToolType(toolRequestDTO.toolType());
        t.setName(toolRequestDTO.name());

        return t;
    }
}
