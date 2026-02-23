package projekt.domain.bikeentity;

import jakarta.persistence.*;
import projekt.domain.accessory.AccessoryEntity;
import projekt.domain.bikedetails.BikeDetails;
import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.domain.category.CategoryEntity;

import java.time.LocalDate;
import java.util.List;

@Entity
public class BikeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private boolean amateur;
    private LocalDate releaseDate;
    private Float weight;
    private Float price;

    @OneToOne(cascade = CascadeType.ALL)
    private BikeDetails bikeDetails;

    @ManyToOne(fetch = FetchType.LAZY)
    private ManufacturerEntity manufacturer;

    @ManyToOne(fetch = FetchType.LAZY)
    private CategoryEntity category;

    @ManyToMany(fetch = FetchType.EAGER, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(name = "bike_accessories", joinColumns = @JoinColumn(name = "bike_id"), inverseJoinColumns = @JoinColumn(name = "accessory_id"))
    private List<AccessoryEntity> accessories;

    public BikeEntity() {
    }

    public BikeEntity(String model, boolean amateur) {
        this.model = model;
        this.amateur = amateur;
    }

    public Long getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean isAmateur() {
        return amateur;
    }

    public void setAmateur(boolean amateur) {
        this.amateur = amateur;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public BikeDetails getBikeDetails() {
        return bikeDetails;
    }

    public void setBikeDetails(BikeDetails bikeDetails) {
        this.bikeDetails = bikeDetails;
    }

    public ManufacturerEntity getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(ManufacturerEntity manufacturer) {
        this.manufacturer = manufacturer;
    }

    public CategoryEntity getCategory() {
        return category;
    }

    public void setCategory(CategoryEntity category) {
        this.category = category;
    }

    public List<AccessoryEntity> getAccessories() {
        return accessories;
    }

    public void setAccessories(List<AccessoryEntity> accessories) {
        this.accessories = accessories;
    }
}
