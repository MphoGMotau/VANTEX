package com.vantex.vantex.service.product;

import com.vantex.vantex.exceptions.ConflictException;
import com.vantex.vantex.exceptions.ResourceNotFoundException;
import com.vantex.vantex.models.Product;
import com.vantex.vantex.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService{

    private final ProductRepository productRepository;

    @Override
    public Product addProduct(Product product) {
        if (productRepository.findByCode(product.getCode()).isPresent()){
            throw new ConflictException("Product already exists");
        }
             return productRepository.save(product);

    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }

    @Override
    public Product getProductByName(String name) {
        return productRepository.findByName(name).
                orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }

    @Override
    public Product getProductByCode(String code) {
        return productRepository.findByCode(code).
                orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }


    @Override
    public void updateProduct(Product product, Long id) {

        if(productRepository.findById(id).isEmpty() && product == null){
            throw new ResourceNotFoundException("Product not found!!!");
        } else{
            Product  oldProduct = productRepository.findById(id).get();
            oldProduct.setName(product.getName());
            oldProduct.setDescription(product.getDescription());
            oldProduct.setCode(product.getCode());
            oldProduct.setPrice(product.getPrice());
            productRepository.save(oldProduct);
        }

    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found!!")
                );

        productRepository.delete(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepository.findByCategoryName(categoryName);
    }
}
