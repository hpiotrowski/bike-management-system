package projekt.dto;

import java.util.Map;

public class ManufacturerReportDTO {
    private Long manufacturerId;
    private String name;
    private String country;
    private int premiumBikesCount;
    private Map<String, Double> averagePricePerCategory;

    public ManufacturerReportDTO(Long manufacturerId, String name, String country, int premiumBikesCount,
            Map<String, Double> averagePricePerCategory) {
        this.manufacturerId = manufacturerId;
        this.name = name;
        this.country = country;
        this.premiumBikesCount = premiumBikesCount;
        this.averagePricePerCategory = averagePricePerCategory;
    }

    public Long getManufacturerId() {
        return manufacturerId;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getPremiumBikesCount() {
        return premiumBikesCount;
    }

    public Map<String, Double> getAveragePricePerCategory() {
        return averagePricePerCategory;
    }
}
