package nl.novi.bac26gereedschapwebapi.dtos.tool;

import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolType;

public class ToolResponseDTO {

    private Long id;
    private ToolType toolType;
    private String name;
    private ToolStatus toolStatus;

    public ToolResponseDTO(){

    }

    public ToolResponseDTO(Long id, ToolType toolType, String name, ToolStatus toolStatus) {
        this.id = id;
        this.toolType = toolType;
        this.name = name;
        this.toolStatus = toolStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ToolType getToolType() {
        return toolType;
    }

    public void setToolType(ToolType toolType) {
        this.toolType = toolType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ToolStatus getToolStatus() {
        return toolStatus;
    }

    public void setToolStatus(ToolStatus toolStatus) {
        this.toolStatus = toolStatus;
    }
}
