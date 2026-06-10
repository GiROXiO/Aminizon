package com.aminizon.store.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "perishable_products")
@DiscriminatorValue("PERISHABLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerishableProduct extends Product{

    @Column(nullable = false)
    private String subtype;

    @Column(nullable = false)
    private String lot;

    @Column(nullable = false)
    private LocalDate expirationDate;
}