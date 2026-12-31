package nl.novi.bac26gereedschapwebapi.entities;

import jakarta.persistence.*;
import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "reservations")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate;

    @Column(name = "loan_period", nullable = false)
    private int loanPeriod;

    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status", nullable = false)
    private ReservationStatus status = ReservationStatus.PENDING;

    @ManyToMany
    @JoinTable(
            name = "reservations_tools",
            joinColumns = @JoinColumn(name = "reservation_id"),
            inverseJoinColumns = @JoinColumn(name = "tool_id"))
     private Set<ToolEntity> tools = new HashSet<>();

    @OneToOne(mappedBy = "reservation")
    private LoanEntity loan;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserProfileEntity user;

    @OneToMany(mappedBy = "reservation")
    private List<ActivityLogEntity> activityLogs = new ArrayList<>();


    public UserProfileEntity getUser() {
        return user;
    }

    public void setUser(UserProfileEntity user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public void setLoanPeriod(int loanPeriod) {
        this.loanPeriod = loanPeriod;
    }

        public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Set<ToolEntity> getTools() {
        return tools;
    }

    public void setTools(Set<ToolEntity> tools) {
        this.tools = tools;
    }

    public LoanEntity getLoan() {
        return loan;
    }

    public void setLoan(LoanEntity loan) {
        this.loan = loan;
    }

    public List<ActivityLogEntity> getActivityLogs() {
        return activityLogs;
    }

    public void setActivityLogs(List<ActivityLogEntity> activityLogs) {
        this.activityLogs = activityLogs;
    }
}
