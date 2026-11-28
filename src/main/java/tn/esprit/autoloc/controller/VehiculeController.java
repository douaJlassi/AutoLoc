package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@AllArgsConstructor
@RestController("/Vehicule")
@Tag(name="gestion de Vehicule ", description = "CRUD")

public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping("/getAllVehicules")
    public List<Vehicule> getVehicule(){
        return vehiculeService.getAllVehicule();
    }

    @Operation(summary = "Ajouter une vehicule")
    @PostMapping("/addVehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.updateVehicule(vehicule);
    }
    @GetMapping("/getVehicule/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id){
        return vehiculeService.getVehiculeById(id);
    }

    @DeleteMapping("/deleteVehicule/{id}")
    public void deleteVehicule(@PathVariable Long id){
        vehiculeService.deleteVehicule(id);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.affecterEquipement(idVehicule,idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.desaffecterEquipement(idVehicule,idEquipement);
    }

    @GetMapping("/getVehiculeByMarque/{marque}")
    public List<Vehicule> getVehiculeByMarque(@PathVariable String marque){
        return vehiculeService.getVehiculeByMarque(marque);
    }
}
