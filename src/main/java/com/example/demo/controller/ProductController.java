package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService service;

    @RequestMapping("/")
    public String Greet() {
        return "Hello Alok";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        // Product p=service.getProductById(id);
        //return ResponseEntity.ok(p);
        Product p = service.getProductById(id);
        if (p != null) {
            return new ResponseEntity<>(service.getProductById(id), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("/products")
    public ResponseEntity<?> addProduct(
            @RequestParam("product") String productJson,
            @RequestPart("imageFile") MultipartFile imageFile) throws IOException {

        // Convert JSON string to Product
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules(); // for LocalDate support
        Product product = mapper.readValue(productJson, Product.class);

        // Save product
        Product savedProduct = service.addProduct(product, imageFile);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
    @GetMapping("/products/{productId}/image")
    public ResponseEntity<byte[]>getImageByProductId(@PathVariable int productId)
    {
Product product=service.getProductById(productId);
byte[] imageFile=product.getImageData();
return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imageFile);
    }
@PutMapping("/products/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestParam Product product,@RequestPart MultipartFile imageFile)
{
    Product product1= null;
    try {
        product1 = service.updateProduct(id,product,imageFile);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    if (product1 != null)
    {
        return new ResponseEntity<>("update",HttpStatus.OK);
    }
    else
    {
        return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
    }
}
@DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id)
{
    Product product=service.getProductById(id);
    if (product != null)
    {
        service.deleteProduct(id);
        return new ResponseEntity<>("Delete",HttpStatus.OK);
    }
    else
    {
        return new ResponseEntity<>("Product Not Found",HttpStatus.NOT_FOUND);
    }
}
@GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
{
List<Product> products=service.searchProduct(keyword);
return new ResponseEntity<>(products, HttpStatus.OK);
}
}
