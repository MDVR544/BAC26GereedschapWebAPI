package nl.novi.bac26gereedschapwebapi.controllers;

import jakarta.validation.Valid;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolResponseDTO;
import nl.novi.bac26gereedschapwebapi.helpers.UrlHelper;
import nl.novi.bac26gereedschapwebapi.services.ToolService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tools")
public class ToolController {

    private final ToolService toolService;
    private final UrlHelper urlHelper;

    public ToolController(ToolService toolService, UrlHelper urlHelper) {
        this.toolService = toolService;
        this.urlHelper = urlHelper;
    }

    @GetMapping
    public ResponseEntity<List<ToolResponseDTO>> getToolsByStatus(@RequestParam(required = false)
                                                                      ToolStatus status) {
        List<ToolResponseDTO> tools = toolService.getToolsByStatus(status);
        return new ResponseEntity<>(tools, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToolResponseDTO> getToolById(@PathVariable Long id) {
        ToolResponseDTO tool = toolService.findToolById(id);
        return new ResponseEntity<>(tool, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ToolResponseDTO> createTool(@RequestBody @Valid ToolRequestDTO toolEntity) {
        ToolResponseDTO newTool = toolService.createTool(toolEntity);
        return ResponseEntity.created(urlHelper.getCurrentUrlWithId(newTool.getId())).body(newTool);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToolResponseDTO> updateTool(@PathVariable Long id,
                                                      @RequestBody @Valid ToolRequestDTO toolEntity) {
        ToolResponseDTO updatedTool = toolService.updateTool(id, toolEntity);
        return new ResponseEntity<>(updatedTool, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTool(@PathVariable Long id) {
        toolService.deleteTool(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
