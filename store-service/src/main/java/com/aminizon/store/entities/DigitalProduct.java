package com.aminizon.store.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "digital_products")
@DiscriminatorValue("DIGITAL")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DigitalProduct extends Product{

    @Column(unique = true)
    private String url;

    @Column(unique = true)
    private String accessKey;
}