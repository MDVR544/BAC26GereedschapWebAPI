package nl.novi.bac26gereedschapwebapi.controllers;

import nl.novi.bac26gereedschapwebapi.dtos.activityLog.ActivityLogResponseDTO;
import nl.novi.bac26gereedschapwebapi.services.ActivityLogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
public class ActivityLogController {
    private final ActivityLogService activityLogService;

    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }

    @GetMapping
    public ResponseEntity<List<ActivityLogResponseDTO>> getAllActivities() {
        List<ActivityLogResponseDTO> activities = activityLogService.findAllActivities();
        return new ResponseEntity<>(activities, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivityLogResponseDTO> getActivitiesById(@PathVariable Long id) {
        ActivityLogResponseDTO activity = activityLogService.findActivityLogById(id);
        return new ResponseEntity<>(activity, HttpStatus.OK);
    }

}
