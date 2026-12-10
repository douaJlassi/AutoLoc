package tn.esprit.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping("/addReservation")
    public Reservation addReservation(@RequestBody Reservation reservation){
        return reservationService.addReservation( reservation);
    }

    @PutMapping("/updateReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation){
        return reservationService.updateReservation(reservation);
    }
    @GetMapping("/getAllReservation")
    public List<Reservation> getReservation(){
        return reservationService.getAllReservations();
    }

    @GetMapping("/getReservation/{id}")
    public Reservation getReservationById(@PathVariable Long id){
        return reservationService.getReservationById(id);
    }

    @DeleteMapping("/deleteReservation/{id}")
    public void deleteReservation(@PathVariable Long id){
        reservationService.deleteReservation(id);
    }

    @GetMapping("/getReservationsByClient/{id}")
    public List<Reservation> getReservationsByClient(@PathVariable Long id){
        return reservationService.getReservationsByClient(id);
    }

    @GetMapping("/countReservationsByClient")
    public List<Object[]> countReservationsByClient(){
        return  reservationService.countReservationsByClient();
    }

    @GetMapping("/ReservationsDto")
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationService.getAllReservationsDto();
    }

    @GetMapping("/clientDto/{idClient}")
    public List<ReservationResponseDto> getReservationsByClientDto(
            @PathVariable Long idClient) {
        return reservationService.getReservationsByClientDto(idClient);
    }
}
