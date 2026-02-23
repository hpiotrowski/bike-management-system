package projekt.service;

import projekt.dto.BikeDTO;
import projekt.dto.BikeFullDTO;
import projekt.dto.AccessoryDTO;
import projekt.domain.accessory.AccessoryEntity;
import projekt.domain.bikeentity.BikeEntity;
import projekt.domain.bikedetails.BikeDetails;
import projekt.dto.BikeRequestDTO;
import projekt.domain.repository.ManufacturerRepository;
import projekt.domain.repository.CategoryRepository;
import projekt.domain.repository.AccessoryRepository;
import projekt.domain.repository.BikeEntityRepository;
import projekt.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BikeDbService {

    private final BikeEntityRepository bikeRepo;
    private final AccessoryRepository accessoryRepo;

    public BikeDbService(BikeEntityRepository bikeRepo,
            AccessoryRepository accessoryRepo,
            ManufacturerRepository manufacturerRepo,
            CategoryRepository categoryRepo) {
        this.bikeRepo = bikeRepo;
        this.accessoryRepo = accessoryRepo;
        this.manufacturerRepo = manufacturerRepo;
        this.categoryRepo = categoryRepo;
    }

    private final ManufacturerRepository manufacturerRepo;
    private final CategoryRepository categoryRepo;

    public void addAccessory(Long bikeId, Long accessoryId) {
        BikeEntity bike = bikeRepo.findById(bikeId)
                .orElseThrow(() -> new ResourceNotFoundException("Bike not found"));

        AccessoryEntity accessory = accessoryRepo.findById(accessoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Accessory not found"));

        if (bike.getAccessories().contains(accessory)) {
            throw new IllegalStateException("Bike already has this accessory");
        }

        bike.getAccessories().add(accessory);
        bikeRepo.save(bike);
    }

    public Iterable<BikeDTO> findAllDTO() {
        List<BikeEntity> entities = bikeRepo.findAll();
        return entities.stream().map(this::toBikeDTO).collect(Collectors.toList());
    }

    public BikeDTO toBikeDTO(BikeEntity bike) {
        String manuName = bike.getManufacturer() != null ? bike.getManufacturer().getName() : null;
        String catName = bike.getCategory() != null ? bike.getCategory().getName() : null;
        return new BikeDTO(bike.getId(), bike.getModel(), bike.isAmateur(), bike.getPrice(),
                manuName, catName, bike.getWeight(), bike.getReleaseDate());
    }

    public BikeEntity create(BikeEntity bike) {
        return bikeRepo.save(bike);
    }

    public BikeEntity create(BikeRequestDTO request) {
        BikeEntity bike = new BikeEntity();
        bike.setModel(request.getModel());
        bike.setPrice(request.getPrice());
        bike.setWeight(request.getWeight());
        bike.setAmateur(request.getAmateur());
        bike.setReleaseDate(request.getReleaseDate());

        if (request.getFrameMaterial() != null || request.getBrakeType() != null) {
            BikeDetails details = new BikeDetails(
                    request.getFrameMaterial(), request.getBrakeType());
            details.setBike(bike);
            bike.setBikeDetails(details);
        }

        if (request.getManufacturerId() != null) {
            bike.setManufacturer(manufacturerRepo.findById(request.getManufacturerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manufacturer not found")));
        }

        if (request.getCategoryId() != null) {
            bike.setCategory(categoryRepo.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found")));
        }

        if (request.getAccessoryIds() != null && !request.getAccessoryIds().isEmpty()) {
            List<AccessoryEntity> accessories = request.getAccessoryIds().stream()
                    .map(id -> accessoryRepo.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Accessory not found")))
                    .collect(Collectors.toList());
            bike.setAccessories(accessories);
        }

        return bikeRepo.save(bike);
    }

    public Iterable<BikeEntity> findAll() {
        return bikeRepo.findAll();
    }

    public List<BikeEntity> search(String model, Float minPrice, Float maxPrice,
            Boolean amateur, String manufacturerName) {
        return bikeRepo.searchBikes(model, minPrice, maxPrice, amateur, manufacturerName);
    }

    public BikeEntity findById(Long id) {
        return bikeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bike with ID " + id + " not found"));
    }

    public BikeEntity update(Long id, BikeRequestDTO request) {
        BikeEntity existing = findById(id);
        existing.setModel(request.getModel());
        existing.setPrice(request.getPrice());
        existing.setWeight(request.getWeight());
        existing.setAmateur(request.getAmateur());
        existing.setReleaseDate(request.getReleaseDate());

        if (request.getManufacturerId() != null) {
            existing.setManufacturer(manufacturerRepo.findById(request.getManufacturerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manufacturer not found")));
        }

        if (request.getCategoryId() != null) {
            existing.setCategory(categoryRepo.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found")));
        }

        return bikeRepo.save(existing);
    }

    public void delete(Long id) {
        if (!bikeRepo.existsById(id)) {
            throw new ResourceNotFoundException("Bike with ID " + id + " not found");
        }
        bikeRepo.deleteById(id);
    }

    public Float calculateBundlePrice(Long bikeId) {
        BikeEntity bike = findById(bikeId);
        float totalPrice = bike.getPrice() != null ? bike.getPrice() : 0.0f;

        if (bike.getAccessories() != null) {
            for (AccessoryEntity acc : bike.getAccessories()) {
                if (acc.getPrice() != null) {
                    totalPrice += acc.getPrice();
                }
            }
        }
        return totalPrice;
    }

    public BikeFullDTO getFullDetails(Long id) {
        BikeEntity bike = findById(id);

        String manuName = bike.getManufacturer() != null ? bike.getManufacturer().getName() : null;
        String catName = bike.getCategory() != null ? bike.getCategory().getName() : null;

        String frameMaterial = null;
        String brakeType = null;
        if (bike.getBikeDetails() != null) {
            frameMaterial = bike.getBikeDetails().getFrameMaterial();
            brakeType = bike.getBikeDetails().getBrakeType();
        }

        List<AccessoryDTO> accessoryDTOs = new java.util.ArrayList<>();
        if (bike.getAccessories() != null) {
            for (AccessoryEntity acc : bike.getAccessories()) {
                accessoryDTOs.add(new AccessoryDTO(acc.getId(), acc.getName(), acc.getPrice(),
                        acc.getType()));
            }
        }

        return new BikeFullDTO(
                bike.getId(),
                bike.getModel(),
                bike.isAmateur(),
                bike.getPrice(),
                manuName,
                catName,
                bike.getWeight(),
                bike.getReleaseDate(),
                frameMaterial,
                brakeType,
                accessoryDTOs);
    }
}
