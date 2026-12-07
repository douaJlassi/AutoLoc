package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {

    Client ajouterClient(Client client);

    Client modifierClient(Client client);

    Client afficherClientById(Long id);

    List<Client> afficherAllClients();

    void supprimerClient(long id);

    ClientResponseDto addClient(ClientRequestDto clientRequestDto);

    ClientResponseDto getClient(Long id);

}
