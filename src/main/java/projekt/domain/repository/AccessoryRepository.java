package projekt.domain.repository;

import org.springframework.data.repository.CrudRepository;

import projekt.domain.accessory.AccessoryEntity;

public interface AccessoryRepository extends CrudRepository<AccessoryEntity, Long> {
}
