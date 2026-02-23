package projekt.controller;

import projekt.dto.ManufacturerDTO;
import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.dto.ManufacturerStats;
import projekt.service.ManufacturerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/db/manufacturers")
public class ManufacturerController {

    private final ManufacturerService manufacturerService;

    public ManufacturerController(ManufacturerService manufacturerService) {
        this.manufacturerService = manufacturerService;
    }

    @PostMapping
    public ResponseEntity<ManufacturerDTO> create(@RequestBody ManufacturerEntity manufacturer) {
        ManufacturerEntity created = manufacturerService.create(manufacturer);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ManufacturerDTO(created.getId(), created.getName(), created.getCountry()));
    }

    @GetMapping
    public ResponseEntity<Iterable<ManufacturerDTO>> getAll() {
        return ResponseEntity.ok(manufacturerService.findAllDTO());
    }

    @GetMapping("/dto-list")
    public ResponseEntity<Iterable<ManufacturerDTO>> getAllDTO() {
        return ResponseEntity.ok(manufacturerService.findAllDTO());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ManufacturerDTO> getById(@PathVariable Long id) {
        ManufacturerEntity manufacturer = manufacturerService.findById(id);
        return ResponseEntity
                .ok(new ManufacturerDTO(manufacturer.getId(), manufacturer.getName(), manufacturer.getCountry()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ManufacturerDTO> update(@PathVariable Long id,
            @RequestBody ManufacturerEntity manufacturer) {
        ManufacturerEntity updated = manufacturerService.update(id, manufacturer);
        return ResponseEntity.ok(new ManufacturerDTO(updated.getId(), updated.getName(), updated.getCountry()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        manufacturerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<Iterable<ManufacturerStats>> getStats() {
        return ResponseEntity.ok(manufacturerService.getStats());
    }

    @GetMapping("/{id}/report")
    public ResponseEntity<projekt.dto.ManufacturerReportDTO> getReport(@PathVariable Long id) {
        return ResponseEntity.ok(manufacturerService.generateReport(id));
    }
}
