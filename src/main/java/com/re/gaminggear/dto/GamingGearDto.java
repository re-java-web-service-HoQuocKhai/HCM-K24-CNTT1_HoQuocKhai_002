package com.re.gaminggear.dto;

import com.re.gaminggear.GearType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Table(schema = "gamingGear")
public class GamingGearDto {
    @NotNull(message = "Product name không được để trống.")
    private String product_name;
    @NotNull(message = "Serial code không được để trống.")
    private String serial_code;
    @DecimalMin(value = "0", message = "Price phải có giá lớn hơn 0.")
    private Double price;
    private GearType type;
    private Boolean is_deleted;
}
