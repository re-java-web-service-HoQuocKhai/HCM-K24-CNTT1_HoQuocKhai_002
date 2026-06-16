package com.re.gaminggear.service;

import com.re.gaminggear.entity.GamingGear;

import java.util.List;

public interface GamingGearService {
    List<GamingGear> getALl();
    void createNewGear(GamingGear gamingGear);
    void deleteGear(Long id);
}
