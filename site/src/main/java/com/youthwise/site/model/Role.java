package com.youthwise.site.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleID;

    private String roleName;
    private String roleCode;
    private String section;
    private boolean status;

    // ✅ Custom constructor for initialization
    public Role(String roleName, String roleCode, String section, boolean status) {
        this.roleName = roleName;
        this.roleCode = roleCode;
        this.section = section;
        this.status = status;
    }

}
