package com.RoleBasedProductAPI.SpringBoot.repository;

import com.RoleBasedProductAPI.SpringBoot.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

}
