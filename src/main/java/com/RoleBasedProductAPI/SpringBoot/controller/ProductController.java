package com.RoleBasedProductAPI.SpringBoot.controller;


import com.RoleBasedProductAPI.SpringBoot.entity.Product;
import com.RoleBasedProductAPI.SpringBoot.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public String createProduct(@RequestBody Product productRequest){

       return productService.createProduct(productRequest);

    }

    @GetMapping("/get/All")
    public List<Product> getAll(){

       return  productService.getAllProducts();

    }

    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product productRequest){

       return productService.updateProduct(id,productRequest);

        }

        @DeleteMapping("/delete/{id}")
       public String DeleteProduct(@PathVariable Long id){

        productService.deleteProduct(id);
        }

    }



