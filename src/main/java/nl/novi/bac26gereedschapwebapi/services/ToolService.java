package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.Activity;
import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.mappers.ToolDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.ReservationRepository;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ToolService {

    private final ToolRepository toolRepository;
    private final ToolDTOMapper toolDTOMapper;
    private final ReservationRepository reservationRepository;
    private final ActivityLogService activityLogService;

    public ToolService(ToolRepository toolRepository, ToolDTOMapper toolDTOMapper, ReservationRepository reservationRepository, ActivityLogService activityLogService) {
        this.toolRepository = toolRepository;
        this.toolDTOMapper = toolDTOMapper;
        this.reservationRepository = reservationRepository;
        this.activityLogService = activityLogService;
    }

    public List<ToolResponseDTO> getToolsByStatus(ToolStatus status) {
        if (status == null){
            status = ToolStatus.AVAILABLE;
        }

        return toolDTOMapper.mapToDto(toolRepository.findByToolStatus(status, Sort.by("id")));
    }

    public ToolResponseDTO findToolById(Long id) {
        ToolEntity toolEntity = getToolEntity(id);

        return toolDTOMapper.mapToDto(toolEntity);
    }

    @Transactional
    public ToolResponseDTO createTool(ToolRequestDTO toolDTO) {
        ToolEntity newTool =  toolDTOMapper.mapToEntity(toolDTO);
        newTool = toolRepository.save(newTool);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                Activity.CREATED_TOOL,
                newTool.getId(),
                null,
                null,
                null
                )
        );
        return toolDTOMapper.mapToDto(newTool);
    }
    @Transactional
    public ToolResponseDTO updateTool(Long id, ToolRequestDTO toolInput) {
        ToolEntity existingTool = getToolEntity(id);

        existingTool.setName(toolInput.name());
        existingTool.setToolType(toolInput.toolType());

        existingTool = toolRepository.save(existingTool);

        activityLogService.createActivityLog(new ActivityLogRequestDTO(
                        Activity.UPDATED_TOOL,
                        existingTool.getId(),
                        null,
                        null,
                        null
                )
        );
       return toolDTOMapper.mapToDto((existingTool));
    }

   @Transactional
   public void deleteTool(Long id) {
       ToolEntity existingTool = getToolEntity(id);

       for(ReservationEntity reservation : reservationRepository.findByTools_Id(id)) {
           if (reservation.getStatus() != ReservationStatus.CONVERTED &&
           reservation.getStatus()!= ReservationStatus.CANCELLED) {

               reservation.getTools().remove(existingTool);
            }
       existingTool.setToolStatus(ToolStatus.OUT_OF_ORDER);
        }

       activityLogService.createActivityLog(new ActivityLogRequestDTO(
                       Activity.REMOVED_TOOL,
                       existingTool.getId(),
                        null,
                        null,
                        null
               )
       );
    }

    private ToolEntity getToolEntity(Long id) {
        ToolEntity existingTool = toolRepository.findById(id).
                orElseThrow(() -> new RecordNotFoundException("Tool " + id + " not found"));
        return existingTool;
    }



}
