package projekt.domain.repository;

import org.springframework.data.repository.CrudRepository;

import projekt.domain.bikedetails.BikeDetails;

public interface BikeDetailsRepository extends CrudRepository<BikeDetails, Long> {
}
