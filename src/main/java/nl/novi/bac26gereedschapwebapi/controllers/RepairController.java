package nl.novi.bac26gereedschapwebapi.controllers;

import jakarta.validation.Valid;
import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairResponseDTO;
import nl.novi.bac26gereedschapwebapi.helpers.UrlHelper;
import nl.novi.bac26gereedschapwebapi.services.RepairService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repairs")
public class RepairController {

    private final RepairService repairService;
    private final UrlHelper urlHelper;

    public RepairController(RepairService repairService, UrlHelper urlHelper) {
        this.repairService = repairService;
        this.urlHelper = urlHelper;
    }

    @GetMapping
    public ResponseEntity<List<RepairResponseDTO>> getAllRepairs() {
        List<RepairResponseDTO> repairs = repairService.findAllRepairs();
        return new ResponseEntity<>(repairs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepairResponseDTO> getRepairById(@PathVariable Long id) {
        RepairResponseDTO repair = repairService.findRepairById(id);
        return new ResponseEntity<>(repair, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RepairResponseDTO> createRepair(@RequestBody @Valid RepairRequestDTO repairRequestDTO) {
        RepairResponseDTO newRepair = repairService.createRepair(repairRequestDTO);
        return ResponseEntity.created(urlHelper.getCurrentUrlWithId(newRepair.getId())).body(newRepair);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RepairResponseDTO> updateRepair(@PathVariable Long id, @RequestBody @Valid RepairRequestDTO repairRequestDTO) {
        RepairResponseDTO updatedRepair = repairService.updateRepair(id, repairRequestDTO);
        return new ResponseEntity<>(updatedRepair, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRepair(@PathVariable Long id) {
        repairService.deleteRepair(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
