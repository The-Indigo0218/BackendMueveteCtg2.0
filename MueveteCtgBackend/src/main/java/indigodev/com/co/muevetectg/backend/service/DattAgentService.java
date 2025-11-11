package indigodev.com.co.muevetectg.backend.service;

import indigodev.com.co.muevetectg.backend.exception.ResourceNotFoundException;
import indigodev.com.co.muevetectg.backend.model.DattAgent;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para manejar la lógica de negocio relacionada con los Agentes DATT.
 */
@Service
public class DattAgentService {

    private final InMemoryRepository repository;

    @Autowired
    public DattAgentService(InMemoryRepository repository) { this.repository = repository; }

    public List<DattAgent> getAvailableAgents() { return repository.findAllAgents(); }

    public DattAgent updateDattAgentStatus(String agentId, boolean status) {
        DattAgent agent = repository.findAgentById(agentId).orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + agentId));
            agent.setInService(status);
            return agent;

    }




}
