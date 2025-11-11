package com.vivek.E_Commerce_backend.modal;

import com.vivek.E_Commerce_backend.domain.HomeCategorySection;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class HomeCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String image;

    @Column(unique = true)
    private String categoryId;

    private HomeCategorySection section;
}
