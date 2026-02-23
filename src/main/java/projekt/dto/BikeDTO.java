package projekt.dto;

public class BikeDTO {
    private Long id;
    private String model;
    private boolean amateur;
    private Float price;
    private String manufacturerName;
    private String categoryName;
    private Float weight;
    private java.time.LocalDate releaseDate;

    public BikeDTO() {
    }

    public BikeDTO(Long id, String model, boolean amateur, Float price, String manufacturerName, String categoryName,
            Float weight, java.time.LocalDate releaseDate) {
        this.id = id;
        this.model = model;
        this.amateur = amateur;
        this.price = price;
        this.manufacturerName = manufacturerName;
        this.categoryName = categoryName;
        this.weight = weight;
        this.releaseDate = releaseDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public java.time.LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(java.time.LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
}
