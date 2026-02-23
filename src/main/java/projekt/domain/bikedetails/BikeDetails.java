package projekt.domain.bikedetails;

import jakarta.persistence.*;
import projekt.domain.bikeentity.BikeEntity;

@Entity
public class BikeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String frameMaterial;
    private String brakeType;

    @OneToOne(mappedBy = "bikeDetails")
    private BikeEntity bike;

    public BikeDetails() {
    }

    public BikeDetails(String frameMaterial, String brakeType) {
        this.frameMaterial = frameMaterial;
        this.brakeType = brakeType;
    }

    public Long getId() {
        return id;
    }

    public String getFrameMaterial() {
        return frameMaterial;
    }

    public void setFrameMaterial(String frameMaterial) {
        this.frameMaterial = frameMaterial;
    }

    public String getBrakeType() {
        return brakeType;
    }

    public void setBrakeType(String brakeType) {
        this.brakeType = brakeType;
    }

    public BikeEntity getBike() {
        return bike;
    }

    public void setBike(BikeEntity bike) {
        this.bike = bike;
    }
}


