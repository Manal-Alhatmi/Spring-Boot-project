package com.codeline.Product.controllers;
import com.codeline.Product.DTO.ProductDTO;
import com.codeline.Product.entities.Product;
import com.codeline.Product.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("create")
    public Product createProduct( @Valid @RequestBody ProductDTO requestObj) throws Exception {
        Product product = productService.saveProduct(requestObj);
        return product;
    }

    @GetMapping("getAll")
    public List<Product> getAllProduct() {
        List<Product> productList = productService.getAllProducts();
        return productList;
    }

    @GetMapping("getById")
    public Product getProductById(@RequestParam int id)throws Exception {
        return productService.getProductById(id);
    }

    @PutMapping("update/{id}")
    public Product updateCourse(@PathVariable Integer id, @Valid @RequestBody ProductDTO updatedObj ) throws Exception {
        return productService.updateProduct(id,updatedObj);
    }

    @DeleteMapping("delete/{id}")
    public String deleteCourse(@PathVariable int id) throws Exception {
        productService.deleteProduct(id);
        return "Success";

    }
}