package projekt.domain.accessory;

import jakarta.persistence.*;
import projekt.domain.bikeentity.BikeEntity;

import java.util.List;

@Entity
public class AccessoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private Float price;

    @ManyToMany(mappedBy = "accessories")
    private List<BikeEntity> bikes;

    public AccessoryEntity() {
    }

    public AccessoryEntity(String name, String type, Float price) {
        this.name = name;
        this.type = type;
        this.price = price;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public List<BikeEntity> getBikes() {
        return bikes;
    }

    public void setBikes(List<BikeEntity> bikes) {
        this.bikes = bikes;
    }
}


