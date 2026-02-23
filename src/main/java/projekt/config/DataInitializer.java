package projekt.config;

import projekt.dto.BikeRequestDTO;
import projekt.domain.accessory.AccessoryEntity;
import projekt.domain.bikedetails.BikeDetails;
import projekt.domain.bikeentity.BikeEntity;
import projekt.domain.category.CategoryEntity;
import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BikeDbService bikeDbService;

    @Autowired
    private ManufacturerService manufacturerService;

    @Autowired
    private AccessoryService accessoryService;

    @Autowired
    private BikeDetailsService bikeDetailsService;

    @Autowired
    private CategoryService categoryService;

    @Override
    public void run(String... args) {
        setUpApp();

    }

    private void setUpApp() {

        ManufacturerEntity giant = manufacturerService.create(new ManufacturerEntity("Giant", "Taiwan"));
        ManufacturerEntity trek = manufacturerService.create(new ManufacturerEntity("Trek", "USA"));
        ManufacturerEntity scott = manufacturerService.create(new ManufacturerEntity("Scott", "Switzerland"));
        ManufacturerEntity kross = manufacturerService.create(new ManufacturerEntity("Kross", "Poland"));

        CategoryEntity mtb = categoryService.create(new CategoryEntity("MTB", "Rowery górskie"));
        CategoryEntity road = categoryService.create(new CategoryEntity("Road", "Rowery szosowe"));
        CategoryEntity city = categoryService.create(new CategoryEntity("City", "Rowery miejskie"));

        AccessoryEntity helm = accessoryService.create(new AccessoryEntity("Kask Pro", "Bezpieczeństwo", 250.0f));
        AccessoryEntity lights = accessoryService.create(new AccessoryEntity("Oświetlenie LED", "Oświetlenie", 120.0f));
        AccessoryEntity lock = accessoryService
                .create(new AccessoryEntity("Zapięcie U-Lock", "Zabezpieczenie", 150.0f));
        AccessoryEntity bell = accessoryService.create(new AccessoryEntity("Dzwonek", "Sygnalizacja", 25.0f));

        BikeEntity b1 = new BikeEntity("Talon 3", true);
        b1.setManufacturer(giant);
        b1.setCategory(mtb);
        b1.setPrice(2500.0f);
        b1.setWeight(13.5f);
        b1.setReleaseDate(LocalDate.of(2023, 3, 15));
        bikeDbService.create(b1);
        bikeDbService.addAccessory(b1.getId(), bell.getId());

        BikeEntity b2 = new BikeEntity("TCR Advanced", false);
        b2.setManufacturer(giant);
        b2.setCategory(road);
        b2.setPrice(12000.0f);
        b2.setWeight(7.8f);
        b2.setReleaseDate(LocalDate.of(2024, 1, 10));

        BikeDetails details2 = new BikeDetails("Karbon Advanced Grade", "Tarczowe Hydrauliczne");
        details2.setBike(b2);
        b2.setBikeDetails(details2);

        bikeDbService.create(b2);

        BikeEntity b3 = new BikeEntity("Supercaliber 9.8", false);
        b3.setManufacturer(trek);
        b3.setCategory(mtb);
        b3.setPrice(24000.0f);
        b3.setWeight(10.2f);
        b3.setReleaseDate(LocalDate.of(2023, 11, 20));
        b3.setReleaseDate(LocalDate.of(2023, 11, 20));

        BikeDetails details3 = new BikeDetails("OCLV Mountain Carbon", "Tarczowe Hydrauliczne Level T");
        details3.setBike(b3);
        b3.setBikeDetails(details3);

        bikeDbService.create(b3);
        bikeDbService.addAccessory(b3.getId(), helm.getId());

        BikeEntity b4 = new BikeEntity("FX 2 Disc", true);
        b4.setManufacturer(trek);
        b4.setCategory(city);
        b4.setPrice(3200.0f);
        b4.setWeight(11.8f);
        b4.setReleaseDate(LocalDate.of(2022, 5, 5));
        bikeDbService.create(b4);
        bikeDbService.addAccessory(b4.getId(), lock.getId());
        bikeDbService.addAccessory(b4.getId(), bell.getId());

        BikeEntity b5 = new BikeEntity("Speedster 40", true);
        b5.setManufacturer(scott);
        b5.setCategory(road);
        b5.setPrice(4500.0f);
        b5.setWeight(10.5f);
        b5.setReleaseDate(LocalDate.of(2023, 7, 12));
        b5.setReleaseDate(LocalDate.of(2023, 7, 12));

        BikeDetails details5 = new BikeDetails("Aluminium 6061", "Szczękowe Tektro");
        details5.setBike(b5);
        b5.setBikeDetails(details5);

        bikeDbService.create(b5);

        BikeEntity b6 = new BikeEntity("Hexagon 5.0", true);
        b6.setManufacturer(kross);
        b6.setCategory(mtb);
        b6.setPrice(1999.0f);
        b6.setWeight(14.2f);
        b6.setReleaseDate(LocalDate.of(2021, 4, 1));
        bikeDbService.create(b6);
        bikeDbService.addAccessory(b6.getId(), lights.getId());

        BikeEntity b7 = new BikeEntity("Trans 3.0", true);
        b7.setManufacturer(kross);
        b7.setCategory(city);
        b7.setPrice(2100.0f);
        b7.setWeight(16.5f);

        BikeDetails details1 = new BikeDetails("Aluminium 6061", "Tarczowe Hydrauliczne");
        details1.setBike(b7);
        b7.setBikeDetails(details1);

        bikeDbService.create(b7);

    }

}
