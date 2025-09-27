package com.ExpanceTacker.ExpanceTacker.Service;

import com.ExpanceTacker.ExpanceTacker.DTO.ExpanceDTO;
import com.ExpanceTacker.ExpanceTacker.Entity.ExpanceEntity;
import com.ExpanceTacker.ExpanceTacker.Repository.ExpanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpanceService {

    private final ExpanceRepository expanceRepository;

    public ExpanceService(ExpanceRepository expanceRepository) {
        this.expanceRepository = expanceRepository;
    }

    private ExpanceDTO ConvertToDTO(ExpanceEntity expenceEntity) {
        ExpanceDTO dto = new ExpanceDTO();
        dto.setTitle(expenceEntity.getTitle());
        dto.setPrice(expenceEntity.getPrice());
        dto.setDescription(expenceEntity.getDescription());
        return dto;
    }

    public List<ExpanceDTO> getAllExpance() {
        return expanceRepository.findAll().stream().map(this::ConvertToDTO).collect(Collectors.toList());
    }

    // CHANGED: This method now accepts a DTO, converts it to an Entity,
    // saves it, and converts the result back to a DTO.
    public ExpanceDTO createExpaance(ExpanceDTO expanceDTO) {
        // Convert DTO to Entity
        ExpanceEntity newExpance = new ExpanceEntity();
        newExpance.setTitle(expanceDTO.getTitle());
        newExpance.setPrice(expanceDTO.getPrice());
        newExpance.setDescription(expanceDTO.getDescription());

        // Save the Entity
        ExpanceEntity savedExpance = expanceRepository.save(newExpance);

        // Convert the saved Entity back to a DTO for the response
        return ConvertToDTO(savedExpance);
    }
}
