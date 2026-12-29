package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.RepairEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.exceptions.InvalidStatusException;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;
import nl.novi.bac26gereedschapwebapi.mappers.RepairDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.RepairRepository;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RepairService {

    private final RepairRepository repairRepository;
    private final RepairDTOMapper repairDTOMapper;
    private final ToolRepository toolRepository;

    public RepairService(RepairRepository repairRepository, RepairDTOMapper repairDTOMapper, ToolRepository toolRepository) {
        this.repairRepository = repairRepository;
        this.repairDTOMapper = repairDTOMapper;
        this.toolRepository = toolRepository;
    }

    public List<RepairResponseDTO> findAllRepairs(){
        return repairDTOMapper.mapToDto(repairRepository.findAll());
    }

    public RepairResponseDTO findRepairById(Long id) {
        RepairEntity repairEntity = getRepairEntity(id);
        return repairDTOMapper.mapToDto(repairEntity);
    }

    @Transactional
    public RepairResponseDTO createRepair(RepairRequestDTO repairRequestDTO) {
        RepairEntity newRepair = repairDTOMapper.mapToEntity(repairRequestDTO);
        ToolEntity tool = getToolEntity(repairRequestDTO.toolId());

        newRepair.setTool(tool);
        tool.setToolStatus(ToolStatus.UNDER_MAINTENANCE);

        newRepair = repairRepository.save(newRepair);
        return repairDTOMapper.mapToDto(newRepair);
    }

    @Transactional
    public RepairResponseDTO updateRepair(Long id, RepairRequestDTO repairRequestDTO) {
        RepairEntity existingRepairEntity = getRepairEntity(id);
        ToolEntity oldTool = existingRepairEntity.getTool();
        ToolEntity newTool;

        if(existingRepairEntity.getReturnDate() == null) {
            if(oldTool.getId().equals(repairRequestDTO.toolId())){
                newTool = oldTool;
            } else {
                oldTool.setToolStatus(ToolStatus.AVAILABLE);
                newTool = getToolEntity(repairRequestDTO.toolId());
            }
            if(repairRequestDTO.returnDate() == null) {
                newTool.setToolStatus(ToolStatus.UNDER_MAINTENANCE);
            } else {
                newTool.setToolStatus(ToolStatus.AVAILABLE);
            }
            existingRepairEntity.setTool(newTool);
        }

        existingRepairEntity.setRepairType(repairRequestDTO.repairType());
        existingRepairEntity.setSendDate(repairRequestDTO.sendDate());
        existingRepairEntity.setReturnDate(repairRequestDTO.returnDate());
        existingRepairEntity.setPrice(repairRequestDTO.price());

        return repairDTOMapper.mapToDto(existingRepairEntity);
    }

    public void deleteRepair(Long id) {
       repairRepository.delete(getRepairEntity(id));
    }

    private RepairEntity getRepairEntity(Long id) {
        RepairEntity existingRepairEntity = repairRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Repair " + id + " not found"));
        return existingRepairEntity;
    }

    private ToolEntity getToolEntity(Long id) {
        ToolEntity existingToolEntity = toolRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Tool " + id + " not found"));
        if (existingToolEntity.getToolStatus() != ToolStatus.AVAILABLE) {
            throw new InvalidStatusException("Tool " + id + " is not Available");
        }
        return existingToolEntity;
    }
}
