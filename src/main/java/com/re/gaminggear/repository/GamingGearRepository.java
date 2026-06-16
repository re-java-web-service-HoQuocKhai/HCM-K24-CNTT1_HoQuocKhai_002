package com.re.gaminggear.repository;

import com.re.gaminggear.dto.GamingGearDto;
import com.re.gaminggear.entity.GamingGear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GamingGearRepository extends JpaRepository<GamingGear, Long> {
}
