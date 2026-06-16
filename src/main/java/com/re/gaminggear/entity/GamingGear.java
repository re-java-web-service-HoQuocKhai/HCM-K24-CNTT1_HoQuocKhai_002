package com.re.gaminggear.entity;

import com.re.gaminggear.GearType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(schema = "gamingGear")
public class GamingGear {
    @Id
    private Long id;
    private String product_name;
    private String serial_code;
    private Double price;
    private GearType type;
    private Boolean is_deleted;
}
