package nl.novi.bac26gereedschapwebapi.entities;

import jakarta.persistence.*;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolType;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tools")
public class ToolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tool_type", nullable = false)
    private ToolType toolType;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "tool_status", nullable = false)
    private ToolStatus toolStatus = ToolStatus.AVAILABLE;

    @ManyToMany(mappedBy = "tools")
    private Set<ReservationEntity> reservations = new HashSet<>();

    @OneToMany(mappedBy = "tool")
    private Set<RepairEntity> repair = new HashSet<>();

    @OneToMany(mappedBy = "tool")
    private List<ActivityLogEntity> activityLogs = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ToolType getToolType() {
        return toolType;
    }

    public void setToolType(ToolType toolType) {
        this.toolType = toolType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ToolStatus getToolStatus() {
        return toolStatus;
    }

    public void setToolStatus(ToolStatus toolStatus) {
        this.toolStatus = toolStatus;
    }

    public Set<ReservationEntity> getReservations() {
        return reservations;
    }

    public void setReservations(Set<ReservationEntity> reservations) {
        this.reservations = reservations;
    }

    public Set<RepairEntity> getRepair() {
        return repair;
    }

    public void setRepair(Set<RepairEntity> repair) {
        this.repair = repair;
    }

    public List<ActivityLogEntity> getActivityLogs() {
        return activityLogs;
    }

    public void setActivityLogs(List<ActivityLogEntity> activityLogs) {
        this.activityLogs = activityLogs;
    }
}
