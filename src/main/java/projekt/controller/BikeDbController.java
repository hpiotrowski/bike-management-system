package projekt.controller;

import projekt.dto.BikeDTO;
import projekt.dto.BikeFullDTO;
import projekt.dto.BikeRequestDTO;
import projekt.domain.bikeentity.BikeEntity;
import projekt.service.BikeDbService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/db/bikes")
public class BikeDbController {

    private final BikeDbService bikeDbService;

    public BikeDbController(BikeDbService bikeDbService) {
        this.bikeDbService = bikeDbService;
    }

    @PostMapping
    public ResponseEntity<BikeDTO> create(
            @Valid @RequestBody BikeRequestDTO bikeRequest) {
        BikeEntity created = bikeDbService.create(bikeRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bikeDbService.toBikeDTO(created));
    }

    @GetMapping
    public ResponseEntity<Iterable<BikeDTO>> getAll() {
        return ResponseEntity.ok(bikeDbService.findAllDTO());
    }

    @GetMapping("/dto-list")
    public ResponseEntity<Iterable<BikeDTO>> getAllDTO() {
        return ResponseEntity.ok(bikeDbService.findAllDTO());
    }

    @GetMapping("/{id}/bundle-price")
    public ResponseEntity<Float> getBundlePrice(@PathVariable Long id) {
        return ResponseEntity.ok(bikeDbService.calculateBundlePrice(id));
    }

    @GetMapping("/{id}/full-details")
    public ResponseEntity<BikeFullDTO> getFullDetails(@PathVariable Long id) {
        return ResponseEntity.ok(bikeDbService.getFullDetails(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<BikeDTO>> search(
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Float minPrice,
            @RequestParam(required = false) Float maxPrice,
            @RequestParam(required = false) Boolean amateur,
            @RequestParam(required = false) String manufacturerName) {

        List<BikeEntity> bikes = bikeDbService.search(model, minPrice, maxPrice, amateur, manufacturerName);
        List<BikeDTO> dtos = bikes.stream().map(bikeDbService::toBikeDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BikeDTO> getById(@PathVariable Long id) {
        BikeEntity bike = bikeDbService.findById(id);
        return ResponseEntity.ok(bikeDbService.toBikeDTO(bike));
    }

    @PostMapping("/{bikeId}/accessories/{accessoryId}")
    public ResponseEntity<Void> addAccessory(@PathVariable Long bikeId, @PathVariable Long accessoryId) {
        bikeDbService.addAccessory(bikeId, accessoryId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<BikeDTO> update(@PathVariable Long id,
            @Valid @RequestBody BikeRequestDTO bikeRequest) {
        BikeEntity updated = bikeDbService.update(id, bikeRequest);
        return ResponseEntity.ok(bikeDbService.toBikeDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bikeDbService.delete(id);
        return ResponseEntity.noContent().build();
    }

}