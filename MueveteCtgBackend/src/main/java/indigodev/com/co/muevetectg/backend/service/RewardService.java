package indigodev.com.co.muevetectg.backend.service;

import indigodev.com.co.muevetectg.backend.exception.ResourceNotFoundException;
import indigodev.com.co.muevetectg.backend.model.Reward;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RewardService {

    final private InMemoryRepository repository;

    @Autowired
    public RewardService(InMemoryRepository repository) {
        this.repository = repository;
    }

    public List<Reward> getAllRewards(){
        return repository.findAllRewards();
    }

    public Reward getRewardById(String id){
        return repository.findRewardById(id).orElseThrow(() -> new ResourceNotFoundException("Reward not found with id: " + id));
    }
}
