package com.springbootacademy.pos.dto;


import com.springbootacademy.pos.entity.enums.MeasuringUnitType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemSaveRequestDTO {




    private String itemName;
    private MeasuringUnitType measuringUnitType;
    private  double balanceQty;
    private  double supplierPrice;
    private  double sellingPrice;


}
