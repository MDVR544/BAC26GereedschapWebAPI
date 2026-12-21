package nl.novi.bac26gereedschapwebapi.services;

import nl.novi.bac26gereedschapwebapi.mappers.ToolDTOMapper;
import nl.novi.bac26gereedschapwebapi.repository.ToolRepository;
import org.springframework.stereotype.Service;

@Service
public class ToolService {

    private final ToolRepository toolRepository;
    private final ToolDTOMapper toolDTOMapper;

    public ToolService(ToolRepository toolRepository, ToolDTOMapper toolDTOMapper) {
        this.toolRepository = toolRepository;
        this.toolDTOMapper = toolDTOMapper;
    }
}
