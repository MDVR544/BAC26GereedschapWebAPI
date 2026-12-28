package nl.novi.bac26gereedschapwebapi.dtos.loan;

import java.time.LocalDate;

public class LoanResponseDTO {

    private Long id;
    private LocalDate loanDate;
    private LocalDate returnDate;

    public LoanResponseDTO() {
    }

    public LoanResponseDTO(Long id, LocalDate loanDate, LocalDate returnDate) {
        this.id = id;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
