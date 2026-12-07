package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule getVehiculeById(Long id);

    Vehicule addVehicule(Vehicule vehicule);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAllVehicule();

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> getVehiculeByMarque(String marque);

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();

    List<Vehicule> getVehiculesByMarque(String marque);

    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);

    List<Vehicule> getVehiculesDisponibles();

    List<Vehicule> getVehiculesByMarqueContaining(String marque);

    List<Vehicule> getVehiculesByModeleStartingWith(String modele);

    List<Vehicule> getVehiculesByTarifSuperieur(BigDecimal tarif);

    List<Vehicule> getVehiculesByTarifInferieur(BigDecimal tarif);

    List<Vehicule> getVehiculesByTarifSuperieurOuEgal(BigDecimal tarif);

}
