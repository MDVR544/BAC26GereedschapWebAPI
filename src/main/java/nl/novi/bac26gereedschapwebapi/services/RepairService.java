package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.Activity;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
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

import java.time.LocalDate;
import java.util.List;

@Service
public class RepairService {

    private final RepairRepository repairRepository;
    private final RepairDTOMapper repairDTOMapper;
    private final ToolRepository toolRepository;
    private final ActivityLogService activityLogService;

    public RepairService(RepairRepository repairRepository, RepairDTOMapper repairDTOMapper, ToolRepository toolRepository, ActivityLogService activityLogService) {
        this.repairRepository = repairRepository;
        this.repairDTOMapper = repairDTOMapper;
        this.toolRepository = toolRepository;
        this.activityLogService = activityLogService;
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

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.CREATED_REPAIR,
                        tool.getId(),
                        null,
                        null,
                        newRepair.getId()
                )
        );
        return repairDTOMapper.mapToDto(newRepair);
    }

    @Transactional
    public RepairResponseDTO updateRepair(Long id, RepairRequestDTO repairRequestDTO) {
        RepairEntity existingRepairEntity = getRepairEntity(id);
        LocalDate oldReturnDate = existingRepairEntity.getReturnDate();
        LocalDate newReturnDate = repairRequestDTO.returnDate();


        if(existingRepairEntity.getReturnDate() == null) {
            ToolEntity newTool = validatieTool(existingRepairEntity, repairRequestDTO);
            existingRepairEntity.setTool(newTool);
            updateToolStatus(newTool, newReturnDate);
        }

        existingRepairEntity.setRepairType(repairRequestDTO.repairType());
        existingRepairEntity.setSendDate(repairRequestDTO.sendDate());
        existingRepairEntity.setReturnDate(repairRequestDTO.returnDate());
        existingRepairEntity.setPrice(repairRequestDTO.price());

        Activity activity = oldReturnDate == null && newReturnDate != null
                ? Activity.FINISHED_REPAIR
                : Activity.UPDATED_REPAIR;

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                activity,
                existingRepairEntity.getTool().getId(),
                null,
                null,
                existingRepairEntity.getId()
            )
        );

        return repairDTOMapper.mapToDto(existingRepairEntity);
    }

    @Transactional
    public void deleteRepair(Long id) {
        RepairEntity existingRepairEntity = getRepairEntity(id);
        repairRepository.delete(existingRepairEntity);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.DELETED_REPAIR,
                        null,
                        null,
                        null,
                        existingRepairEntity.getId()
                )
        );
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

    private ToolEntity validatieTool(RepairEntity repair, RepairRequestDTO repairRequestDTO) {
        ToolEntity oldTool = repair.getTool();
        ToolEntity newTool;

        if(oldTool.getId().equals(repairRequestDTO.toolId())) {
            newTool = oldTool;
        } else {
            oldTool.setToolStatus(ToolStatus.AVAILABLE);
            newTool = getToolEntity(repairRequestDTO.toolId());
        }

        return newTool;
    }

    private void updateToolStatus(ToolEntity tool, LocalDate returnDate) {
        if(returnDate == null) {
            tool.setToolStatus(ToolStatus.UNDER_MAINTENANCE);

        } else {
            tool.setToolStatus(ToolStatus.AVAILABLE);
        }
    }
}
