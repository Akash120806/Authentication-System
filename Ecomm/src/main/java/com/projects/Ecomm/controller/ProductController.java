package com.projects.Ecomm.controller;

import com.projects.Ecomm.model.Product;
import com.projects.Ecomm.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
@CrossOrigin

public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("/allproduct")
    public ResponseEntity<List<Product>> getAll(){
        return new ResponseEntity<>(productService.getAllProduct(),HttpStatus.ACCEPTED );
    }
    @GetMapping("/findbyid/{id}")
    public ResponseEntity<Product> getbyId(@PathVariable int id){
        Product pro = productService.getbyId(id).orElse(null);
        if(pro!=null){
            return new ResponseEntity<>(pro, HttpStatus.OK);

        }
        else{
            return new   ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/addProduct")
    public ResponseEntity<?> addProduct(@RequestPart Product product , @RequestPart MultipartFile image) throws IOException {
        productService.addproduct(product , image);
        return new ResponseEntity<>(product.getId(),HttpStatus.CREATED);
    }
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> fetchimage(@PathVariable int id){
        Product pro = productService.getbyId(id).orElse(null);
        if (pro == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(pro.getImageData(), HttpStatus.OK);    }
}
