package projekt.service;

import projekt.dto.ManufacturerDTO;
import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.dto.ManufacturerStats;
import projekt.domain.repository.ManufacturerRepository;
import projekt.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import projekt.domain.repository.BikeEntityRepository;
import projekt.dto.ManufacturerReportDTO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Transactional
public class ManufacturerService {

    private final ManufacturerRepository manufacturerRepo;

    private final BikeEntityRepository bikeRepo;

    public ManufacturerService(ManufacturerRepository manufacturerRepo,
            BikeEntityRepository bikeRepo) {
        this.manufacturerRepo = manufacturerRepo;
        this.bikeRepo = bikeRepo;
    }

    public ManufacturerEntity create(ManufacturerEntity manufacturer) {
        return manufacturerRepo.save(manufacturer);
    }

    public Iterable<ManufacturerEntity> findAll() {
        return manufacturerRepo.findAll();
    }

    public Iterable<ManufacturerDTO> findAllDTO() {
        return StreamSupport.stream(manufacturerRepo.findAll().spliterator(), false)
                .map(m -> new ManufacturerDTO(m.getId(), m.getName(), m.getCountry()))
                .collect(Collectors.toList());
    }

    public ManufacturerEntity findById(Long id) {
        return manufacturerRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Manufacturer with ID " + id + " not found"));
    }

    public ManufacturerEntity update(Long id, ManufacturerEntity data) {
        ManufacturerEntity existing = findById(id);
        existing.setName(data.getName());
        existing.setCountry(data.getCountry());
        return manufacturerRepo.save(existing);
    }

    public void delete(Long id) {
        if (!manufacturerRepo.existsById(id)) {
            throw new ResourceNotFoundException("Manufacturer with ID " + id + " not found");
        }
        manufacturerRepo.deleteById(id);
    }

    public Iterable<ManufacturerStats> getStats() {
        return manufacturerRepo.countBikesPerManufacturer();
    }

    public ManufacturerReportDTO generateReport(Long manufacturerId) {
        ManufacturerEntity manufacturer = findById(manufacturerId);

        List<Object[]> avgPrices = bikeRepo.getAveragePricePerCategoryForManufacturer(manufacturerId);
        Map<String, Double> priceMap = new HashMap<>();
        for (Object[] row : avgPrices) {
            String category = (String) row[0];
            Double avgPrice = (Double) row[1];
            priceMap.put(category, avgPrice);
        }

        int premiumCount = bikeRepo.countHeavilyEquippedBikes(manufacturerId, 2);

        return new ManufacturerReportDTO(
                manufacturer.getId(),
                manufacturer.getName(),
                manufacturer.getCountry(),
                premiumCount,
                priceMap);
    }
}
