package nl.novi.bac26gereedschapwebapi.services;


import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ActivityLogEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.entities.UserProfileEntity;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;
import nl.novi.bac26gereedschapwebapi.mappers.ActivityLogDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.ActivityLogRepository;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import nl.novi.bac26gereedschapwebapi.repository.UserProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ActivityLogService {

    private final ActivityLogDTOMapper activityLogDTOMapper;
    private final ActivityLogRepository activityLogRepository;
    private final ToolRepository toolRepository;
    private final UserProfileRepository userProfileRepository;

    public ActivityLogService(ActivityLogDTOMapper activityLogDTOMapper, ActivityLogRepository activityLogRepository, ToolRepository toolRepository, UserProfileRepository userProfileRepository) {
        this.activityLogDTOMapper = activityLogDTOMapper;
        this.activityLogRepository = activityLogRepository;
        this.toolRepository = toolRepository;
        this.userProfileRepository = userProfileRepository;
    }

    public List<ActivityLogResponseDTO> findAllActivities() {
        return activityLogDTOMapper.mapToDto(activityLogRepository.findAll());
    }

    public ActivityLogResponseDTO findActivityLogById(Long id) {
        ActivityLogEntity activityLogEntity = getActivityEntity(id);
        return activityLogDTOMapper.mapToDto(activityLogEntity);
    }

    @Transactional
    public void createActivityLog(ActivityLogRequestDTO activityLogRequestDTO) {
        ActivityLogEntity activityLogEntity = activityLogDTOMapper.mapToEntity(activityLogRequestDTO);

        if(activityLogRequestDTO.toolId() != null) {
            activityLogEntity.setTool(getToolEntity(activityLogRequestDTO.toolId()));
        }
        if(activityLogRequestDTO.userId() != null) {
            activityLogEntity.setUser(getUserEntity(activityLogRequestDTO.userId()));
        }

        activityLogRepository.save(activityLogEntity);
    }

    private ActivityLogEntity getActivityEntity(Long id) {
        ActivityLogEntity existingActivityEntity = activityLogRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("ActivityLog " + id +" not found"));
        return existingActivityEntity;
    }

    private ToolEntity getToolEntity(Long id) {
        ToolEntity existingToolEntity = toolRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Tool " + id +" not found"));
        return existingToolEntity;
    }

    private UserProfileEntity getUserEntity(Long id) {
        UserProfileEntity existingUserEntity = userProfileRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("User " + id +" not found"));
        return existingUserEntity;
    }

}
