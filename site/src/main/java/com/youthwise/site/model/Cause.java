package com.youthwise.site.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "causes")
public class Cause {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private boolean status;



    // ✅ Custom constructor for easier initialization
    public Cause( String name, boolean status) {
        this.name = name;
        this.status = status;
    }


}


