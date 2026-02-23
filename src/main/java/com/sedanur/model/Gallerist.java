package com.sedanur.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "gallerist")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Gallerist extends BaseEntity {
    @Column(name = "first_name")
    private String firstName;
    @Column(name ="last_name" )
    private String lastName;

    @OneToOne(cascade = CascadeType.ALL)
    private Address address;

}
