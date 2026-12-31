package nl.novi.bac26gereedschapwebapi.dtos.activityLog;

import nl.novi.bac26gereedschapwebapi.Enums.Activity;

import java.time.LocalDate;

public class ActivityLogResponseDTO {

    private Long id;
    private Activity activity;
    private Long toolId;
    private Long userId;
    private Long reservationId;
    private Long repairId;
    private LocalDate creationDate;

    public ActivityLogResponseDTO(Long id, Activity activity, Long toolId, Long userId, Long reservationId, Long repairId, LocalDate creationDate) {
        this.id = id;
        this.activity = activity;
        this.toolId = toolId;
        this.userId = userId;
        this.reservationId = reservationId;
        this.repairId = repairId;
        this.creationDate = creationDate;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public Long getToolId() {
        return toolId;
    }

    public void setToolId(Long toolId) {
        this.toolId = toolId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public Long getRepairId() {
        return repairId;
    }

    public void setRepairId(Long repairId) {
        this.repairId = repairId;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

}
