package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/contrat")

public class ContratController {

    private final IContratService contratService;

    @GetMapping("/getAllContrat")
    public List<Contrat> getContrat(){

        return contratService.listerContrats();
    }

    @Operation(summary = "Ajouter une contrat")
    @PostMapping("/addContrat")
    public Contrat addContrat(@RequestBody Contrat contrat){

        return contratService.ajouterContrat(contrat);
    }

    @PutMapping("/updateContrat")
    public Contrat updateContrat(@RequestBody Contrat contrat){

        return contratService.modifierContrat(contrat);
    }
    @GetMapping("/getContrat/{id}")
    public Contrat getContratById(@PathVariable Long id){
        return contratService.afficherContratById(id);
    }

    @DeleteMapping("/deleteContrat/{id}")
    public void deleteContrat(@PathVariable Long id){
        contratService.supprimerContrat(id);
    }
}
