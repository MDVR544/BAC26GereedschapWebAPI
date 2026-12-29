package nl.novi.bac26gereedschapwebapi.mappers;

import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairRequestDTO;
import nl.novi.bac26gereedschapwebapi.dtos.repair.RepairResponseDTO;
import nl.novi.bac26gereedschapwebapi.entities.RepairEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RepairDTOMapper implements DTOMapper<RepairResponseDTO, RepairRequestDTO, RepairEntity> {


    @Override
    public RepairResponseDTO mapToDto(RepairEntity repair) {
        return new RepairResponseDTO(
                repair.getId(),
                repair.getRepairType(),
                repair.getPrice(),
                repair.getSendDate(),
                repair.getReturnDate()
        );
    }

    @Override
    public List<RepairResponseDTO> mapToDto(List<RepairEntity> repairs) {
        return repairs.stream().map(this::mapToDto).toList();
    }

    @Override
    public RepairEntity mapToEntity(RepairRequestDTO repairRequestDTO) {
        RepairEntity r = new RepairEntity();
        r.setRepairType(repairRequestDTO.repairType());
        r.setPrice(repairRequestDTO.price());
        r.setSendDate(repairRequestDTO.sendDate());
        r.setReturnDate(repairRequestDTO.returnDate());

        return r;
    }
}
