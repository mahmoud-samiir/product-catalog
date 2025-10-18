package com.ecom.productcatalog.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

//@Entity
//@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "products") // عشان ميدخلش في recursion
@EqualsAndHashCode(of = "id")   // بس id في equals/hashCode

public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "category",
                cascade= CascadeType.ALL,
                    fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<Product> products;

}
