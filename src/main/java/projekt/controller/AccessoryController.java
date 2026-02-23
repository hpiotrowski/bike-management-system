package projekt.controller;

import projekt.dto.AccessoryDTO;
import projekt.domain.accessory.AccessoryEntity;
import projekt.service.AccessoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/db/accessories")
public class AccessoryController {

    private final AccessoryService accessoryService;

    public AccessoryController(AccessoryService accessoryService) {
        this.accessoryService = accessoryService;
    }

    @PostMapping
    public ResponseEntity<AccessoryDTO> create(@RequestBody AccessoryEntity accessory) {
        AccessoryEntity created = accessoryService.create(accessory);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AccessoryDTO(created.getId(), created.getName(), created.getPrice(), created.getType()));
    }

    @GetMapping
    public ResponseEntity<Iterable<AccessoryDTO>> getAll() {
        return ResponseEntity.ok(accessoryService.findAllDTO());
    }

    @GetMapping("/dto-list")
    public ResponseEntity<Iterable<AccessoryDTO>> getAllDTO() {
        return ResponseEntity.ok(accessoryService.findAllDTO());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccessoryDTO> getById(@PathVariable Long id) {
        AccessoryEntity accessory = accessoryService.findById(id);
        return ResponseEntity.ok(
                new AccessoryDTO(accessory.getId(), accessory.getName(), accessory.getPrice(), accessory.getType()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccessoryDTO> update(@PathVariable Long id, @RequestBody AccessoryEntity accessory) {
        AccessoryEntity updated = accessoryService.update(id, accessory);
        return ResponseEntity
                .ok(new AccessoryDTO(updated.getId(), updated.getName(), updated.getPrice(), updated.getType()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        accessoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
