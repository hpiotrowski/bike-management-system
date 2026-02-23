package projekt.dto;

public class BikeDetailsDTO {
    private Long id;
    private String frameMaterial;
    private String brakeType;
    private Long bikeId;

    public BikeDetailsDTO() {
    }

    public BikeDetailsDTO(Long id, String frameMaterial, String brakeType, Long bikeId) {
        this.id = id;
        this.frameMaterial = frameMaterial;
        this.brakeType = brakeType;
        this.bikeId = bikeId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getBikeId() {
        return bikeId;
    }

    public void setBikeId(Long bikeId) {
        this.bikeId = bikeId;
    }
}
