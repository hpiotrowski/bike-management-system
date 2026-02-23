package projekt.service;

import projekt.domain.bikedetails.BikeDetails;
import projekt.domain.repository.BikeDetailsRepository;
import projekt.dto.BikeDetailsDTO;
import projekt.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Transactional
public class BikeDetailsService {

    private final BikeDetailsRepository bikeDetailsRepo;

    public BikeDetailsService(BikeDetailsRepository bikeDetailsRepo) {
        this.bikeDetailsRepo = bikeDetailsRepo;
    }

    public BikeDetails create(BikeDetails bikeDetails) {
        return bikeDetailsRepo.save(bikeDetails);
    }

    public Iterable<BikeDetails> findAll() {
        return bikeDetailsRepo.findAll();
    }

    public Iterable<BikeDetailsDTO> findAllDTO() {
        return StreamSupport.stream(bikeDetailsRepo.findAll().spliterator(), false)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public BikeDetails findById(Long id) {
        return bikeDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BikeDetails with ID " + id + " not found"));
    }

    public BikeDetailsDTO findByIdDTO(Long id) {
        return toDTO(findById(id));
    }

    private BikeDetailsDTO toDTO(BikeDetails entity) {
        return new BikeDetailsDTO(
                entity.getId(),
                entity.getFrameMaterial(),
                entity.getBrakeType(),
                entity.getBike() != null ? entity.getBike().getId() : null);
    }

    public BikeDetails update(Long id, BikeDetails data) {
        BikeDetails existing = findById(id);
        existing.setFrameMaterial(data.getFrameMaterial());
        existing.setBrakeType(data.getBrakeType());
        return bikeDetailsRepo.save(existing);
    }

    public void delete(Long id) {
        if (!bikeDetailsRepo.existsById(id)) {
            throw new ResourceNotFoundException("BikeDetails with ID " + id + " not found");
        }
        bikeDetailsRepo.deleteById(id);
    }
}
