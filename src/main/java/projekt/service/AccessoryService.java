package projekt.service;

import projekt.dto.AccessoryDTO;
import projekt.domain.accessory.AccessoryEntity;
import projekt.domain.repository.AccessoryRepository;
import projekt.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Transactional
public class AccessoryService {

    private final AccessoryRepository accessoryRepo;

    public AccessoryService(AccessoryRepository accessoryRepo) {
        this.accessoryRepo = accessoryRepo;
    }

    public AccessoryEntity create(AccessoryEntity accessory) {
        return accessoryRepo.save(accessory);
    }

    public Iterable<AccessoryEntity> findAll() {
        return accessoryRepo.findAll();
    }

    public Iterable<AccessoryDTO> findAllDTO() {
        return StreamSupport.stream(accessoryRepo.findAll().spliterator(), false)
                .map(a -> new AccessoryDTO(a.getId(), a.getName(), a.getPrice(), a.getType()))
                .collect(Collectors.toList());
    }

    public AccessoryEntity findById(Long id) {
        return accessoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accessory with ID " + id + " not found"));
    }

    public AccessoryEntity update(Long id, AccessoryEntity data) {
        AccessoryEntity existing = findById(id);
        existing.setName(data.getName());
        existing.setType(data.getType());
        existing.setPrice(data.getPrice());
        return accessoryRepo.save(existing);
    }

    public void delete(Long id) {
        if (!accessoryRepo.existsById(id)) {
            throw new ResourceNotFoundException("Accessory with ID " + id + " not found");
        }
        accessoryRepo.deleteById(id);
    }
}
