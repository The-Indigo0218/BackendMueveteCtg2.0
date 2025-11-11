package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.model.Reward;
import indigodev.com.co.muevetectg.backend.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("api/rewards")
public class RewardController {

    final private RewardService rewardService;

    @Autowired
    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping("/{id}")
    public Reward getRewardById(@PathVariable String id) {
        return rewardService.getRewardById(id);
    }

    @GetMapping("/all")
    public List<Reward> getAllRewards() {
        return rewardService.getAllRewards();
    }

}
