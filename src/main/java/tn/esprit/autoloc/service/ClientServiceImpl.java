package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class ClientServiceImpl implements IClientService{

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client afficherClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> afficherAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void supprimerClient(long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public ClientResponseDto addClient(ClientRequestDto clientRequestDto) {

        Client client = clientMapper.toEntity(clientRequestDto);
        Client savedClient = clientRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    @Override
    public ClientResponseDto getClient(Long id) {

        Client client = clientRepository.findById(id).orElse(null);
        return clientMapper.toDto(client);
    }
}
