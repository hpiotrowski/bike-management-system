package projekt.domain.manufacturer;

import jakarta.persistence.*;
import projekt.domain.bikeentity.BikeEntity;

import java.util.List;
import java.util.Set;

@Entity
public class ManufacturerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String country;

    @OneToMany(mappedBy = "manufacturer", fetch = FetchType.EAGER)
    private Set<BikeEntity> bikes;

    public ManufacturerEntity() {
    }

    public ManufacturerEntity(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Set<BikeEntity> getBikes() {
        return bikes;
    }

    public void setBikes(Set<BikeEntity> bikes) {
        this.bikes = bikes;
    }
}
