package com.aminizon.store.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "physical_products")
@DiscriminatorValue("PHYSICAL")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PhysicalProduct extends Product{

    @Column(nullable = false)
    private BigDecimal weight;

    @Column(nullable = false)
    private String dimensions;
}