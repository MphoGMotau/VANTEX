package com.vantex.vantex.service.product;

import com.vantex.vantex.models.Product;

import java.util.List;

public interface IProductService {
    // CRUD -> create, read , Update and Delete

    Product addProduct(Product product);

    Product getProductById(Long id);
    Product getProductByName(String name);
    Product getProductByCode(String code);

    Product updateProduct(Product product, Long id);
    void deleteProduct(Long id);

    List<Product> getAllProducts();
    List<Product> getProductsByCategoryName(String category);



}
