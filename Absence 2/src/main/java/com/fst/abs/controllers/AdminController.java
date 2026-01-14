package com.fst.abs.controllers;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.fst.abs.entities.Admin;
import com.fst.abs.repositories.AdminRepository;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/admins")

public class AdminController {
	

	    private final AdminRepository adminRepository;

	    public AdminController(AdminRepository adminRepository) {
	        this.adminRepository = adminRepository;
	    }

	    @GetMapping
	    public List<Admin> getAllAdmins() {
	        return adminRepository.findAll();
	    }

	    @PostMapping
	    public Admin addAdmin(@RequestBody Admin admin) {
	        return adminRepository.save(admin);
	    }

	    @PutMapping("/{id}")
	    public Admin updateAdmin(@PathVariable Long id, @RequestBody Admin newAdmin) {
	        return adminRepository.findById(id).map(admin -> {
	            admin.setNom(newAdmin.getNom());
	            admin.setPrenom(newAdmin.getPrenom());
	            admin.setEmail(newAdmin.getEmail());
	            admin.setMotDePasse(newAdmin.getMotDePasse());
	            return adminRepository.save(admin);
	        }).orElseThrow();
	    }

	    @DeleteMapping("/{id}")
	    public void deleteAdmin(@PathVariable Long id) {
	        adminRepository.deleteById(id);
	    }
	}

