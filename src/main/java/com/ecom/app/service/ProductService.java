package com.ecom.app.service;


import com.ecom.app.dto.ProductRequest;
import com.ecom.app.dto.ProductResponse;
import com.ecom.app.model.Product;
import com.ecom.app.repository.ProductRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {


    @Autowired
    private  ProductRepository productRepository;

    public List<ProductResponse> getAllProducts() {
        return productRepository.findByActiveTrue()
                .stream().map(this::mapToProductResponse)
                .collect(Collectors.toList());


    }

    public ProductResponse addNewProduct(ProductRequest productRequest) {

        Product product = new Product();
        mapProductRequestToProduct(product,productRequest);
        Product savedProduct = productRepository.save(product);
       return mapToProductResponse(savedProduct);
    }

    private void mapProductRequestToProduct(Product product , ProductRequest response){

        product.setName(response.getName());
        product.setCategory(response.getCategory());
        product.setDescription(response.getDescription());
        product.setPrice(response.getPrice());
        product.setImageUrl(response.getImageUrl());
        product.setStockQuantity(response.getStockQuantity());


    }

    private ProductResponse mapToProductResponse(Product savedProduct){
        ProductResponse response = new ProductResponse();
        response.setName(savedProduct.getName());
        response.setCategory(savedProduct.getCategory());
        response.setPrice(savedProduct.getPrice());
        response.setDescription(savedProduct.getDescription());
        response.setId(savedProduct.getId());
        response.setImageUrl(savedProduct.getImageUrl());
        response.setActive(savedProduct.getActive());
        response.setStockQuantity(savedProduct.getStockQuantity());
        return response;
    }

    public Optional<ProductResponse> updateProduct(Long id , ProductRequest productRequest) {
     return productRepository.findById(id)
             .map(product -> {
                 mapProductRequestToProduct(product,productRequest);
               Product saveProduct =  productRepository.save(product);
                 return mapToProductResponse(saveProduct) ;

             });


    }

    public Boolean deleteProduct(Long id) {
       return productRepository.findById(id)
               .map(product->{
                   product.setActive(false);
                   productRepository.save(product);
                   return true;
               }).orElse(false);

    }

    public List<ProductResponse> searchProduct(String keyword) {
            return productRepository.searchProduct(keyword)
                    .stream()
                    .map(this::mapToProductResponse)
                    .collect(Collectors.toList());
    }
}
