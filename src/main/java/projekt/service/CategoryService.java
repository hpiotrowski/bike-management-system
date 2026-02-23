package projekt.service;

import projekt.dto.CategoryDTO;
import projekt.domain.category.CategoryEntity;
import projekt.domain.repository.CategoryRepository;
import projekt.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepo;

    public CategoryService(CategoryRepository categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    public CategoryEntity create(CategoryEntity category) {
        return categoryRepo.save(category);
    }

    public Iterable<CategoryEntity> findAll() {
        return categoryRepo.findAll();
    }

    public Iterable<CategoryDTO> findAllDTO() {
        return StreamSupport.stream(categoryRepo.findAll().spliterator(), false)
                .map(c -> new CategoryDTO(c.getId(), c.getName()))
                .collect(Collectors.toList());
    }

    public CategoryEntity findById(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with ID " + id + " not found"));
    }

    public CategoryEntity update(Long id, CategoryEntity data) {
        CategoryEntity existing = findById(id);
        existing.setName(data.getName());
        existing.setDescription(data.getDescription());
        return categoryRepo.save(existing);
    }

    public void delete(Long id) {
        if (!categoryRepo.existsById(id)) {
            throw new ResourceNotFoundException("Category with ID " + id + " not found");
        }
        categoryRepo.deleteById(id);
    }
}
