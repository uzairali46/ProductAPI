package com.RoleBasedProductAPI.SpringBoot.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Table(name ="Product")
@Data
public class Category {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)

    public Long id;
    public String name;

}
