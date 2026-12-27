package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.Enums.ReservationStatus;
import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.reservation.ReservationResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import nl.novi.bac26gereedschapwebapi.exceptions.InvalidStatusException;
import nl.novi.bac26gereedschapwebapi.exceptions.RecordNotFoundException;
import nl.novi.bac26gereedschapwebapi.mappers.ReservationDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.ReservationRepository;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationDTOMapper reservationDTOMapper;
    private final ToolRepository toolRepository;

    public ReservationService(ReservationRepository reservationRepository, ReservationDTOMapper reservationDTOMapper, ToolRepository toolRepository) {
        this.reservationRepository = reservationRepository;
        this.reservationDTOMapper = reservationDTOMapper;
        this.toolRepository = toolRepository;
    }

    public List<ReservationResponseDTO> findAllReservations() {
        return reservationDTOMapper.mapToDto(reservationRepository.findAll());
    }

    public ReservationResponseDTO findReservationById(Long id)  {
        ReservationEntity reservationEntity = getReservationEntity(id);
        return reservationDTOMapper.mapToDto(reservationEntity);
    }

    @Transactional
    public ReservationResponseDTO createReservation(ReservationRequestDTO reservationDTO) {
        ReservationEntity newReservation = reservationDTOMapper.mapToEntity(reservationDTO);

        Set<ToolEntity> newTools =
                assignToolsToReservation(reservationDTO.toolIds());

        updateToolStatus(newTools);

        newReservation.setTools(newTools);

        newReservation = reservationRepository.save(newReservation);

        return reservationDTOMapper.mapToDto(newReservation);
    }

    @Transactional
    public ReservationResponseDTO updateReservation(Long id, ReservationRequestDTO reservationInput) {
        ReservationEntity existingReservation = getReservationEntity(id);

        validateReservationStatus(existingReservation);

        Set<ToolEntity> oldTools =
                new HashSet<>(existingReservation.getTools());

        Set<ToolEntity> newTools =
                assignToolsToReservation(reservationInput.toolIds(), oldTools);

        updateToolStatus(oldTools, newTools);

        existingReservation.setReservationDate(reservationInput.reservationDate());
        existingReservation.setLoanPeriod(reservationInput.loanPeriod());
        existingReservation.setTools(newTools);
        existingReservation.setStatus(ReservationStatus.PENDING);
        existingReservation = reservationRepository.save(existingReservation);

        return reservationDTOMapper.mapToDto(existingReservation);
    }

    @Transactional
    public void deleteReservation(Long id) {
        ReservationEntity existingReservation = getReservationEntity(id);

        if(existingReservation.getStatus() == ReservationStatus.CONVERTED ||
                existingReservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidStatusException("A cancelled or converted reservation cannot be cancelled");
        }
        existingReservation.setStatus(ReservationStatus.CANCELLED);

        for(ToolEntity tool : existingReservation.getTools()){
            tool.setToolStatus(ToolStatus.AVAILABLE);
        }

    }

    private ReservationEntity getReservationEntity(Long id) {
        ReservationEntity existingReservation = reservationRepository.findById(id).
                orElseThrow(() -> new RecordNotFoundException("Reservation " + id + " not found"));
        return existingReservation;
    }

    private void validateReservationStatus(ReservationEntity reservation) {
        if(reservation.getStatus() == ReservationStatus.CONVERTED ||
                reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidStatusException("A cancelled or converted reservation cannot be updated");
        }
    }

    private void updateToolStatus (Set<ToolEntity> newTools){
        for(ToolEntity tool : newTools){
            tool.setToolStatus(ToolStatus.RESERVED);
        }
    }
    private void updateToolStatus(Set<ToolEntity> oldTools, Set<ToolEntity> newTools) {
        for(ToolEntity tool : oldTools){
            if(!newTools.contains(tool)){
                tool.setToolStatus(ToolStatus.AVAILABLE);
            }
        }

        for(ToolEntity tool : newTools){
            tool.setToolStatus(ToolStatus.RESERVED);
        }
    }

    private Set<ToolEntity> assignToolsToReservation(Set<Long> toolIds) {
        return assignToolsToReservation(toolIds, new HashSet<>());
    }
    // reservering tijdlijn moet hier nog toegevoegd worden als check of gereedschap wel toegevoegd kan worden.
    private Set<ToolEntity> assignToolsToReservation(Set<Long> toolIds, Set<ToolEntity> existingTools) {
        List<ToolEntity> tools = toolRepository.findAllById(toolIds);

        if (tools.size() != toolIds.size()) {
            throw new RecordNotFoundException("One or more requested tools were not found");
        }

        for (ToolEntity tool : tools){
            if (tool.getToolStatus() != ToolStatus.AVAILABLE && !existingTools.contains(tool)) {
                throw new InvalidStatusException("One or more requested tools are not available");
            }
        }

        return new HashSet<>(tools);

    }

}
