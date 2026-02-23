package projekt.dto;

import java.util.List;

public class BikeFullDTO extends BikeDTO {
    private String frameMaterial;
    private String brakeType;
    private List<AccessoryDTO> accessories;

    public BikeFullDTO(Long id, String model, boolean amateur, Float price, String manufacturerName,
            String categoryName, Float weight, java.time.LocalDate releaseDate,
            String frameMaterial, String brakeType, List<AccessoryDTO> accessories) {
        super(id, model, amateur, price, manufacturerName, categoryName, weight, releaseDate);
        this.frameMaterial = frameMaterial;
        this.brakeType = brakeType;
        this.accessories = accessories;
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

    public List<AccessoryDTO> getAccessories() {
        return accessories;
    }

    public void setAccessories(List<AccessoryDTO> accessories) {
        this.accessories = accessories;
    }
}
