package com.sedanur.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "address")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor


public class Address extends BaseEntity {

    @Column(name = "city")
    private String city;

    @Column(name = "district")
    private  String district;

    @Column(name = "street")
    private String street;

    @Column(name = "neighborhood")
    private String neighborhood;



}
