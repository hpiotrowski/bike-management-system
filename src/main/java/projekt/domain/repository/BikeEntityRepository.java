package projekt.domain.repository;

import projekt.domain.bikeentity.BikeEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BikeEntityRepository extends JpaRepository<BikeEntity, Long> {

        List<BikeEntity> findByModelAndAmateur(String model, boolean amateur);

        List<BikeEntity> findByModelOrAmateur(String model, boolean amateur);

        @Query("SELECT b FROM BikeEntity b WHERE b.amateur = true")
        List<BikeEntity> findAmateurBikes();

        @Query("SELECT b FROM BikeEntity b " +
                        "LEFT JOIN b.manufacturer m " +
                        "WHERE (:model IS NULL OR LOWER(b.model) LIKE LOWER(CONCAT('%', :model, '%'))) " +
                        "AND (:minPrice IS NULL OR b.price >= :minPrice) " +
                        "AND (:maxPrice IS NULL OR b.price <= :maxPrice) " +
                        "AND (:amateur IS NULL OR b.amateur = :amateur) " +
                        "AND (:manufacturerName IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :manufacturerName, '%')))")
        List<BikeEntity> searchBikes(
                        @Param("model") String model,
                        @Param("minPrice") Float minPrice,
                        @Param("maxPrice") Float maxPrice,
                        @Param("amateur") Boolean amateur,
                        @Param("manufacturerName") String manufacturerName);

        @Query(value = "SELECT * FROM bike_entity WHERE weight > :minWeight", nativeQuery = true)
        List<BikeEntity> findBikesHeavierThan(@Param("minWeight") Float minWeight);

        @Query("SELECT c.name, AVG(b.price) " +
                        "FROM BikeEntity b " +
                        "JOIN b.category c " +
                        "WHERE b.manufacturer.id = :manufacturerId " +
                        "GROUP BY c.name")
        List<Object[]> getAveragePricePerCategoryForManufacturer(@Param("manufacturerId") Long manufacturerId);

        @Query(value = "SELECT COUNT(*) FROM bike_entity b " +
                        "WHERE b.manufacturer_id = :manufacturerId " +
                        "AND (SELECT COUNT(*) FROM bike_accessories ba WHERE ba.bike_id = b.id) >= :minAccessories", nativeQuery = true)
        int countHeavilyEquippedBikes(@Param("manufacturerId") Long manufacturerId,
                        @Param("minAccessories") int minAccessories);
}
