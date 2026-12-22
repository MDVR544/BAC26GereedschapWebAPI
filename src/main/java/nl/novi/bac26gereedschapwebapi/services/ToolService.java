package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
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

    public ToolService(ToolRepository toolRepository, ToolDTOMapper toolDTOMapper, ReservationRepository reservationRepository) {
        this.toolRepository = toolRepository;
        this.toolDTOMapper = toolDTOMapper;
        this.reservationRepository = reservationRepository;
    }

    public List<ToolResponseDTO> getToolsByStatus(ToolStatus status) {
        if (status == null){
            status = ToolStatus.AVAILABLE;
        }

        return toolDTOMapper.mapToDto(toolRepository.findByToolStatus(status, Sort.by("id")));
    }

    public ToolResponseDTO findToolById(Long id){
        ToolEntity toolEntity = GetToolEntity(id);

        return toolDTOMapper.mapToDto(toolEntity);
    }

    public ToolResponseDTO createTool(ToolRequestDTO toolDTO) {
        ToolEntity newTool =  toolDTOMapper.mapToEntity(toolDTO);
        newTool = toolRepository.save(newTool);
        return toolDTOMapper.mapToDto(newTool);
    }

    public ToolResponseDTO updateTool(Long id, ToolRequestDTO toolInput) {
        ToolEntity existingTool = GetToolEntity(id);

        existingTool.setName(toolInput.name());
        existingTool.setToolType(toolInput.toolType());

       existingTool = toolRepository.save(existingTool);
       return toolDTOMapper.mapToDto((existingTool));
    }

   @Transactional
   public void deleteTool(Long id){
       ToolEntity existingTool = GetToolEntity(id);


       for(ReservationEntity reservation : reservationRepository.findByTools_Id(id)){
           if (reservation.getStatus() != ReservationStatus.CONVERTED &&
           reservation.getStatus()!= ReservationStatus.CANCELLED){

               reservation.getTools().remove(existingTool);
            }
       existingTool.setToolStatus(ToolStatus.OUT_OF_ORDER);
        }
    }

    private ToolEntity GetToolEntity(Long id) {
        ToolEntity existingTool = toolRepository.findById(id).
                orElseThrow(() -> new RecordNotFoundException("Tool " + id + " not found"));
        return existingTool;
    }



}
