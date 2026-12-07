package tn.esprit.autoloc.service;


import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceService {

    Agence addAgence(Agence agence);

    Agence updateAgence(Agence agence);

    Agence getAgenceById(Long id);

    List<Agence> getAgences();

    void deleteAgence(Long id);

    Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    List<Agence> getAgencesByNomEndingWith(String suffixe);
}
