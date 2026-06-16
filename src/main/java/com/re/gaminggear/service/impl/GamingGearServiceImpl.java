package com.re.gaminggear.service.impl;

import com.re.gaminggear.entity.GamingGear;
import com.re.gaminggear.mapper.request.GamingGearRequest;
import com.re.gaminggear.repository.GamingGearRepository;
import com.re.gaminggear.service.GamingGearService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GamingGearServiceImpl implements GamingGearService {
    private GamingGearRepository gamingGearRepository;
    private GamingGearRequest gamingGearRequest;

    public List<GamingGear> getALl() {
        return gamingGearRepository.findAll();
    }

    public void createNewGear(GamingGear gamingGear) {
        gamingGearRepository.save(gamingGear);
    }

    public void deleteGear(Long id){
        gamingGearRepository.deleteById(id);
    }
}
