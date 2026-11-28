package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@AllArgsConstructor

public class AgenceServiceImpl implements IAgenceService{

    private final AgenceRepository agenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        agenceRepository.save(agence);
        agence.getVehicules().forEach(vehicule -> {
            vehicule.setAgence(agence);
            agenceRepository.save(agence);
        });
        return agence;
    }

    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences(){
        List<Agence> agences = agenceRepository.findAll();
        Integer nbAgences = agences.size();
        System.out.println("Nombre de Agences " + nbAgences);
        System.out.println("Heure et date :"+ LocalDateTime.now());
    }
}
