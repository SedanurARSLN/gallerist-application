package com.sedanur.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "gallerist_car" ,uniqueConstraints = {@UniqueConstraint(columnNames = {"gallerist_id", "car_id"}, name = "uq_galerist_car")})
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

public class GalleristCar extends BaseEntity{

    @ManyToOne(cascade = CascadeType.ALL)
   private Gallerist gallerist;

    @OneToOne(cascade = CascadeType.ALL)
    private Car car;


}
