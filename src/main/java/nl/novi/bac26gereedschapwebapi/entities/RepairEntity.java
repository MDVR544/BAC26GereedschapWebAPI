package nl.novi.bac26gereedschapwebapi.entities;

import jakarta.persistence.*;
import nl.novi.bac26gereedschapwebapi.Enums.RepairType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "repairs")
public class RepairEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column( name = "repair_type", nullable = false)
    private RepairType repairType;

    @Column(nullable = false)
    private double price;

    @Column(name = "send_date", nullable = false)
    private LocalDate sendDate;

    @Column(name = "return_date")
    private LocalDate returnDate;

    @ManyToOne
    @JoinColumn(name = "tool_id", nullable = false)
    private ToolEntity tool;

    @OneToMany(mappedBy = "repair")
    private List<ActivityLogEntity> activityLogs = new ArrayList<>();

//    private byte repairReport;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RepairType getRepairType() {
        return repairType;
    }

    public void setRepairType(RepairType repairType) {
        this.repairType = repairType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getSendDate() {
        return sendDate;
    }

    public void setSendDate(LocalDate sendDate) {
        this.sendDate = sendDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public ToolEntity getTool() {
        return tool;
    }

    public void setTool(ToolEntity tool) {
        this.tool = tool;
    }

    public List<ActivityLogEntity> getActivityLogs() {
        return activityLogs;
    }

    public void setActivityLogs(List<ActivityLogEntity> activityLogs) {
        this.activityLogs = activityLogs;
    }
}
