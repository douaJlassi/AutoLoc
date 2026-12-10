package tn.esprit.autoloc.dto;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;
@Getter
@Setter
public class ReservationResponseDto {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    private String nomClient;
    private String prenomClient;

    private String immatriculationVehicule;
    private String marqueVehicule;
    private String modeleVehicule;

}
