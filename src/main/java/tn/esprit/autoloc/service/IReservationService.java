package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDto;

import java.util.List;

public interface IReservationService {

    Reservation getReservationById(Long id);

    List<Reservation> getAllReservations();

    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    void deleteReservation(Long id);

    List<Reservation> getReservationsByClient(Long idClient);

    List<Object[]> countReservationsByClient();

    List<ReservationResponseDto> getAllReservationsDto();

    List<ReservationResponseDto> getReservationsByClientDto(Long idClient);

}
