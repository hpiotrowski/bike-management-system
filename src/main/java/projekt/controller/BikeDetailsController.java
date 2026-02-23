package projekt.controller;

import projekt.domain.bikedetails.BikeDetails;
import projekt.dto.BikeDetailsDTO;
import projekt.service.BikeDetailsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/db/bikedetails")
public class BikeDetailsController {

    private final BikeDetailsService bikeDetailsService;

    public BikeDetailsController(BikeDetailsService bikeDetailsService) {
        this.bikeDetailsService = bikeDetailsService;
    }

    @PostMapping
    public ResponseEntity<BikeDetails> create(@RequestBody BikeDetails bikeDetails) {
        BikeDetails created = bikeDetailsService.create(bikeDetails);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping
    public ResponseEntity<Iterable<BikeDetailsDTO>> getAll() {
        return ResponseEntity.ok(bikeDetailsService.findAllDTO());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BikeDetailsDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bikeDetailsService.findByIdDTO(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BikeDetails> update(@PathVariable Long id, @RequestBody BikeDetails bikeDetails) {
        BikeDetails updated = bikeDetailsService.update(id, bikeDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bikeDetailsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
