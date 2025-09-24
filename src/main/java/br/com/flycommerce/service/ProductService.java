package br.com.flycommerce.service;

import br.com.flycommerce.model.Product;
import br.com.flycommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public List<Product> saveAll(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public Product getProductById(Long id) {
        return productRepository
                .findById(id)
                .orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageData(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());

        return productRepository.save(product);
    }

    public Product updateProductById(Product product, MultipartFile multipartFile) throws IOException {
        product.setImageData(multipartFile.getBytes());
        product.setImageName(multipartFile.getOriginalFilename());
        product.setImageType(multipartFile.getContentType());

        return productRepository.save(product);
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }

    public Object[] searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }
}
