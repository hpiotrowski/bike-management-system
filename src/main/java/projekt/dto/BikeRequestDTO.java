package projekt.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

import projekt.validation.StartWithUppercase;

public class BikeRequestDTO {

    @NotBlank(message = "Model is required")
    @StartWithUppercase(message = "Model name must start with uppercase letter")
    private String model;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Float price;

    @NotNull(message = "Weight is required")
    @Min(value = 0, message = "Weight must be positive")
    private Float weight;

    @NotNull(message = "Amateur status is required")
    private Boolean amateur;

    private LocalDate releaseDate;

    private Long manufacturerId;
    private Long categoryId;

    private String frameMaterial;
    private String brakeType;
    private java.util.List<Long> accessoryIds;

    public BikeRequestDTO() {
    }

    public BikeRequestDTO(String model, Float price, Float weight, Boolean amateur, LocalDate releaseDate,
            Long manufacturerId, Long categoryId, String frameMaterial, String brakeType,
            java.util.List<Long> accessoryIds) {
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.amateur = amateur;
        this.releaseDate = releaseDate;
        this.manufacturerId = manufacturerId;
        this.categoryId = categoryId;
        this.frameMaterial = frameMaterial;
        this.brakeType = brakeType;
        this.accessoryIds = accessoryIds;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Boolean getAmateur() {
        return amateur;
    }

    public void setAmateur(Boolean amateur) {
        this.amateur = amateur;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Long getManufacturerId() {
        return manufacturerId;
    }

    public void setManufacturerId(Long manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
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

    public java.util.List<Long> getAccessoryIds() {
        return accessoryIds;
    }

    public void setAccessoryIds(java.util.List<Long> accessoryIds) {
        this.accessoryIds = accessoryIds;
    }
}
