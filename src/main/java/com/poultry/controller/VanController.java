
package com.poultry.controller;

import com.poultry.model.Van;
import com.poultry.service.VanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vans")
public class VanController {

    @Autowired
    private VanService vanService;

    @GetMapping
    public List<Van> getAllVans() {
        return vanService.getAllVans();
    }

    @GetMapping("/{id}")
    public Van getVanById(@PathVariable Long id) {
        return vanService.getVanById(id);
    }

    @PostMapping
    public Van addVan(@RequestBody Van van) {
        return vanService.saveVan(van);
    }

    @PutMapping("/{id}")
    public Van updateVan(@PathVariable Long id, @RequestBody Van van) {
        return vanService.updateVan(id, van);
    }

    @DeleteMapping("/{id}")
    public void deleteVan(@PathVariable Long id) {
        vanService.deleteVan(id);
    }
}
