package com.RoleBasedProductAPI.SpringBoot.service;

import com.RoleBasedProductAPI.SpringBoot.entity.Product;
import com.RoleBasedProductAPI.SpringBoot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    final private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String createProduct(Product productRequest) {

        Product product = new Product();

        product.setName(productRequest.getName());
        product.setCategoryID(productRequest.getCategoryID());
        product.setPrice(productRequest.getPrice());
        product.setQuantity(productRequest.getQuantity());

        productRepository.save(product);
        return "product created successfully";

    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();

    }

    public Product updateProduct(Long id,Product productRequest) {

        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("id not found"));

        product.setName(productRequest.getName());
        product.setCategoryID(productRequest.getCategoryID());
        product.setPrice(productRequest.getPrice());
        product.setQuantity(productRequest.getQuantity());

        return productRepository.save(product);
    }


    public String deleteProduct(Long id) {

        productRepository.deleteById(id);
        return "deleted successfully";
    }
}
