package com.sedanur.model;

import com.sedanur.enums.CarStatusType;
import com.sedanur.enums.CurrencyType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Table(name = "car")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Car extends BaseEntity{
    private String plaka;
    private String model;
    private String brand;
    private Integer productionYear;
    private BigDecimal damagePrice;

    @Enumerated(EnumType.STRING)
    private CurrencyType currencyType;

    @Enumerated(EnumType.STRING)
    private CarStatusType carStatusType;

}
