package nl.novi.bac26gereedschapwebapi.mappers;

import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ActivityLogEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ActivityLogDTOMapper implements DTOMapper<ActivityLogResponseDTO, ActivityLogRequestDTO, ActivityLogEntity> {

    @Override
    public ActivityLogResponseDTO mapToDto(ActivityLogEntity activityLog) {
        Long toolId = null;
        Long userId = null;
        Long reservationId = null;
        Long repairId = null;

        if(activityLog.getTool() != null) {
            toolId = activityLog.getTool().getId();
        }
        if(activityLog.getUser() != null) {
            userId = activityLog.getUser().getId();
        }
        if(activityLog.getReservation() != null) {
            reservationId = activityLog.getReservation().getId();
        }
        if(activityLog.getRepair() != null) {
            repairId = activityLog.getRepair().getId();
        }


        return new ActivityLogResponseDTO(
                activityLog.getId(),
                activityLog.getActivity(),
                toolId,
                userId,
                reservationId,
                repairId,
                activityLog.getCreationDate()
                );
    }
    @Override
    public List<ActivityLogResponseDTO> mapToDto(List<ActivityLogEntity> activityLogs) {
        return activityLogs.stream().map(this::mapToDto).toList();
    }

    @Override
    public ActivityLogEntity mapToEntity(ActivityLogRequestDTO activityLogRequestDTO) {
        ActivityLogEntity a = new ActivityLogEntity();
        a.setActivity(activityLogRequestDTO.activity());

        return a;
    }

}
