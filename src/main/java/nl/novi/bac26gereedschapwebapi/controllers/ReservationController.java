package nl.novi.bac26gereedschapwebapi.controllers;

import jakarta.validation.Valid;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationResponseDTO;
import nl.novi.bac26gereedschapwebapi.helpers.UrlHelper;
import nl.novi.bac26gereedschapwebapi.services.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final UrlHelper urlHelper;

    public ReservationController(ReservationService reservationService, UrlHelper urlHelper) {
        this.reservationService = reservationService;
        this.urlHelper = urlHelper;
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponseDTO>> getAllReservations() {
        List<ReservationResponseDTO> reservations = reservationService.findAllReservations();
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> getReservationById(@PathVariable Long id) {
        ReservationResponseDTO reservation = reservationService.findReservationById(id);

        return new ResponseEntity<>(reservation, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> createReservation(@RequestBody @Valid ReservationRequestDTO reservationRequest) {
        ReservationResponseDTO newReservation = reservationService.createReservation(reservationRequest);
        return ResponseEntity.created(urlHelper.getCurrentUrlWithId(newReservation.getId())).body(newReservation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> updateReservation(@PathVariable Long id,
                                                                    @RequestBody @Valid ReservationRequestDTO reservationRequestDTO) {
        ReservationResponseDTO updatedReservation = reservationService.updateReservation(id, reservationRequestDTO);
        return new ResponseEntity<>(updatedReservation, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
