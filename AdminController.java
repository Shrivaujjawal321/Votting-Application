package com.example.vottingApp.Controller;

import com.example.vottingApp.Entity.*;
import com.example.vottingApp.Service.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService;
    private final UserService userService;

    public AdminController(AdminService adminService, UserService userService) {
        this.adminService = adminService;
        this.userService = userService;
    }

    @PostMapping("/elections")
    public Election createElection(@RequestParam String title) {
        return adminService.createElection(title);
    }

    @PostMapping("/elections/{id}/candidates")
    public Candidate addCandidate(@PathVariable Long id, @RequestParam String name) {
        return adminService.addCandidate(id, name);
    }

    @GetMapping("/elections/{id}/results")
    public Object getResults(@PathVariable Long id) {
        return adminService.getResults(id);
    }
}
