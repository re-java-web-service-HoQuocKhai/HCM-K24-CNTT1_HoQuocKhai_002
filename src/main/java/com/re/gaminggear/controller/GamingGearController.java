package com.re.gaminggear.controller;

import com.re.gaminggear.dto.GamingGearDto;
import com.re.gaminggear.entity.GamingGear;
import com.re.gaminggear.service.impl.GamingGearServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/v1")
public class GamingGearController {
    private GamingGearServiceImpl gamingGearService;

    @PostMapping("/gears")
    public void createGear(GamingGear gamingGear) {
        gamingGearService.createNewGear(gamingGear);
    }

    @GetMapping("/gears")
    public List<GamingGear> getAll() {
        return gamingGearService.getALl();
    }

    @PutMapping("/gears/1")
    public GamingGear updateGear(GamingGear gamingGear, GamingGear updateGear) {
        gamingGear = updateGear;
        return gamingGear;
    }

    @PutMapping("/gears/1")
    public GamingGear deleteGear(GamingGear gamingGear) {
        gamingGear.setIs_deleted(true);
        return gamingGear;
    }
}
