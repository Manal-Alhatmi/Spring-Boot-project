package com.codeline.Product.services;

import com.codeline.Product.DTO.ProductDTO;
import com.codeline.Product.entities.Product;
import com.codeline.Product.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public List<Product> getAllProducts() {
        List<Product> allProducts = productRepository.findAll();
        List<Product> activeProducts = new ArrayList<>();
        for (Product p : allProducts) {
            if (p != null && Boolean.TRUE.equals(p.getIsActive())) {
                activeProducts.add(p);
            }
        }
        return activeProducts;
    }


    public Product saveProduct(ProductDTO dto) {
        Product product=new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setCreatedDate(new Date());
        product.setIsActive(Boolean.TRUE);
        return productRepository.save(product);
    }

    public Product updateProduct(Integer id, ProductDTO dto) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            existingProduct.setName(dto.getName());
            existingProduct.setCategory(dto.getCategory());
            existingProduct.setPrice(dto.getPrice());
            existingProduct.setQuantity(dto.getQuantity());
            existingProduct.setUpdatedDate(new Date());
            return productRepository.save(existingProduct);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteProduct(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            existingProduct.setUpdatedDate(new Date());
            existingProduct.setIsActive(Boolean.FALSE);
            productRepository.save(existingProduct);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Product getProductById(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            return existingProduct;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}