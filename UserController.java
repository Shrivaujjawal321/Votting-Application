package com.example.vottingApp.Controller;

import com.example.vottingApp.Entity.Vote;
import com.example.vottingApp.Service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/vote")
    public Vote castVote(@RequestParam String userId,
                         @RequestParam Long electionId,
                         @RequestParam Long candidateId) {
        return userService.castVote(userId, electionId, candidateId);
    }
}
