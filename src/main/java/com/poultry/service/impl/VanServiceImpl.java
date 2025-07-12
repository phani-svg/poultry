
package com.poultry.service.impl;

import com.poultry.model.Van;
import com.poultry.repository.VanRepository;
import com.poultry.service.VanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VanServiceImpl implements VanService {

    @Autowired
    private VanRepository vanRepository;

    @Override
    public List<Van> getAllVans() {
        return vanRepository.findAll();
    }

    @Override
    public Van getVanById(Long id) {
        return vanRepository.findById(id).orElse(null);
    }

    @Override
    public Van saveVan(Van van) {
        return vanRepository.save(van);
    }

    @Override
    public Van updateVan(Long id, Van van) {
        van.setId(id);
        return vanRepository.save(van);
    }

    @Override
    public void deleteVan(Long id) {
        vanRepository.deleteById(id);
    }
}
