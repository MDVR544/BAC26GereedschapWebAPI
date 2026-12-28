package nl.novi.bac26gereedschapwebapi.dtos.reservation;

import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;


import java.time.LocalDate;

public class ReservationResponseDTO {
    private long Id;
    private LocalDate reservationDate;
    private int loanPeriod;
    private ReservationStatus status;

    public ReservationResponseDTO(long id, LocalDate reservationDate, int loanPeriod, ReservationStatus status) {
        Id = id;
        this.reservationDate = reservationDate;
        this.loanPeriod = loanPeriod;
        this.status = status;
    }

    public ReservationResponseDTO(){

    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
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
}
