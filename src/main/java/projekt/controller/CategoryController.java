package projekt.controller;

import projekt.dto.CategoryDTO;
import projekt.domain.category.CategoryEntity;
import projekt.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/db/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> create(@RequestBody CategoryEntity category) {
        CategoryEntity created = categoryService.create(category);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CategoryDTO(created.getId(), created.getName()));
    }

    @GetMapping
    public ResponseEntity<Iterable<CategoryDTO>> getAll() {
        return ResponseEntity.ok(categoryService.findAllDTO());
    }

    @GetMapping("/dto-list")
    public ResponseEntity<Iterable<CategoryDTO>> getAllDTO() {
        return ResponseEntity.ok(categoryService.findAllDTO());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getById(@PathVariable Long id) {
        CategoryEntity category = categoryService.findById(id);
        return ResponseEntity.ok(new CategoryDTO(category.getId(), category.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO> update(@PathVariable Long id, @RequestBody CategoryEntity category) {
        CategoryEntity updated = categoryService.update(id, category);
        return ResponseEntity.ok(new CategoryDTO(updated.getId(), updated.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
