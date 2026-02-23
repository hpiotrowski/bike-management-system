package projekt.controller;

import projekt.dto.BikeDTO;
import projekt.dto.BikeFullDTO;
import projekt.dto.BikeRequestDTO;
import projekt.domain.bikeentity.BikeEntity;
import projekt.domain.manufacturer.ManufacturerEntity;
import projekt.dto.ManufacturerStats;
import projekt.service.AccessoryService;
import projekt.service.BikeDbService;
import projekt.service.CategoryService;
import projekt.service.ManufacturerService;

import org.springframework.stereotype.Controller;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final BikeDbService bikeService;
    private final ManufacturerService manufacturerService;
    private final CategoryService categoryService;
    private final AccessoryService accessoryService;

    public AdminController(BikeDbService bikeService, ManufacturerService manufacturerService,
            CategoryService categoryService,
            AccessoryService accessoryService) {
        this.bikeService = bikeService;
        this.manufacturerService = manufacturerService;
        this.categoryService = categoryService;
        this.accessoryService = accessoryService;
    }

    @GetMapping("/dashboard")
    public String getDashboard(
            @RequestParam(required = false) String modelName,
            @RequestParam(required = false) Float minPrice,
            @RequestParam(required = false) Float maxPrice,
            @RequestParam(required = false) Boolean amateur,
            @RequestParam(required = false) String manufacturer,
            Model model) {

        Iterable<BikeDTO> bikes;
        if (modelName != null || minPrice != null || maxPrice != null || amateur != null || manufacturer != null) {

            List<BikeEntity> filteredBikes = bikeService.search(
                    modelName, minPrice, maxPrice, amateur, manufacturer);

            bikes = filteredBikes.stream().map(bikeService::toBikeDTO)
                    .collect(Collectors.toList());
        } else {
            bikes = bikeService.findAllDTO();
        }

        Iterable<ManufacturerStats> stats = manufacturerService.getStats();

        model.addAttribute("bikes", bikes);
        model.addAttribute("stats", stats);
        model.addAttribute("accessories", accessoryService.findAll());

        model.addAttribute("paramModel", modelName);
        model.addAttribute("paramMinPrice", minPrice);
        model.addAttribute("paramMaxPrice", maxPrice);
        model.addAttribute("paramAmateur", amateur);
        model.addAttribute("paramManufacturer", manufacturer);

        return "dashboard";
    }

    @GetMapping("/bikes/{id}")
    public String getBikeDetails(@PathVariable Long id, Model model) {
        BikeFullDTO bike = bikeService.getFullDetails(id);
        model.addAttribute("bike", bike);
        return "bike_details";
    }

    @PostMapping("/manufacturers/add")
    public String createManufacturer(ManufacturerEntity manufacturer) {
        manufacturerService.create(manufacturer);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/accessories/add")
    public String createAccessory(projekt.domain.accessory.AccessoryEntity accessory) {
        accessoryService.create(accessory);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/bikes/add")
    public String getAddBikeForm(Model model) {
        model.addAttribute("bike", new BikeRequestDTO());
        model.addAttribute("manufacturers", manufacturerService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("accessories", accessoryService.findAll());
        return "bike_form";
    }

    @PostMapping("/bikes/add")
    public String addBike(
            @Valid @ModelAttribute("bike") BikeRequestDTO bikeRequest,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("manufacturers", manufacturerService.findAll());
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("accessories", accessoryService.findAll());
            return "bike_form";
        }

        bikeService.create(bikeRequest);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/bikes/delete/{id}")
    public String deleteBike(@PathVariable Long id) {
        bikeService.delete(id);
        return "redirect:/admin/dashboard";
    }
}
