package com.RoleBasedProductAPI.SpringBoot.repository;

import com.RoleBasedProductAPI.SpringBoot.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
