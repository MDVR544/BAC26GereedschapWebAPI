package nl.novi.bac26gereedschapwebapi.controllers;

import jakarta.validation.Valid;
import nl.novi.bac26gereedschapwebapi.dtos.loan.LoanRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.loan.LoanResponseDTO;
import nl.novi.bac26gereedschapwebapi.helpers.UrlHelper;
import nl.novi.bac26gereedschapwebapi.services.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;
    private final UrlHelper urlHelper;

    public LoanController(LoanService loanService, UrlHelper urlHelper) {
        this.loanService = loanService;
        this.urlHelper = urlHelper;
    }

    @GetMapping
    public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {
        List<LoanResponseDTO> loans = loanService.findAllLoans();
        return new ResponseEntity<>(loans, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDTO> getLoanById(@PathVariable Long id) {
        LoanResponseDTO loan = loanService.findLoanById(id);
        return new ResponseEntity<>(loan, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<LoanResponseDTO> createLoan(@RequestBody @Valid LoanRequestDTO loanRequestDTO) {
        LoanResponseDTO newLoan = loanService.createLoan(loanRequestDTO);
        return ResponseEntity.created(urlHelper.getCurrentUrlWithId(newLoan.getId())).body(newLoan);
    }

    @PutMapping()
    public ResponseEntity<LoanResponseDTO> updateLoan(@RequestBody @Valid LoanRequestDTO loanRequestDTO) {
        LoanResponseDTO updatedLoan = loanService.updateLoan(loanRequestDTO);
        return new ResponseEntity<>(updatedLoan, HttpStatus.OK);
    }
}
