package com.projects.Ecomm.service;

import com.projects.Ecomm.model.Product;
import com.projects.Ecomm.repo.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepo productrepo;
    public ProductService(ProductRepo productrepo){
        this.productrepo=productrepo;
    }
    public List<Product> getAllProduct(){
        return productrepo.findAll();
    }
    public Optional<Product> getbyId(int id){
        return productrepo.findById(id);
    }
    public void addproduct(Product product , MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageData(image.getBytes());
        product.setImageType(image.getContentType());
        productrepo.save(product);
    }


}
