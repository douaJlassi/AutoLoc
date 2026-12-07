package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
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

    @GetMapping("/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence){
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence(){
        return vehiculeService.countVehiculesByAgence();
    }

    @GetMapping("/byMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/byCategorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(
            @PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }

    @GetMapping("/byMarqueContaining/{marque}")
    public List<Vehicule> getVehiculesByMarqueContaining(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueContaining(marque);
    }

    @GetMapping("/byModeleStartingWith/{modele}")
    public List<Vehicule> getVehiculesByModeleStartingWith(
            @PathVariable String modele) {
        return vehiculeService.getVehiculesByModeleStartingWith(modele);
    }

    @GetMapping("/tarif/superieur/{tarif}")
    public List<Vehicule> getVehiculesByTarifSuperieur(
            @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifSuperieur(tarif);
    }

    @GetMapping("/tarif/inferieur/{tarif}")
    public List<Vehicule> getVehiculesByTarifInferieur(
            @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifInferieur(tarif);
    }

    @GetMapping("/tarif/superieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesByTarifSuperieurOuEgal(
            @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifSuperieurOuEgal(tarif);
    }
}
