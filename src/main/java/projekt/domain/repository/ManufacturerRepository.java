package projekt.domain.repository;

import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.dto.ManufacturerStats;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ManufacturerRepository extends CrudRepository<ManufacturerEntity, Long> {

    @Query("SELECT new projekt.dto.ManufacturerStats(m.name, COUNT(b)) " +
            "FROM ManufacturerEntity m LEFT JOIN m.bikes b GROUP BY m.name")
    List<ManufacturerStats> countBikesPerManufacturer();
}
