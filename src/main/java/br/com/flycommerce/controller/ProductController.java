package br.com.flycommerce.controller;

import br.com.flycommerce.model.Product;
import br.com.flycommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.FOUND);
    }

//    @PostMapping
//    public ResponseEntity<List<Product>> saveAllProducts(@RequestBody List<Product> products){
//        return new ResponseEntity<>(productService.saveAll(products), HttpStatus.CREATED);
//    }

    @PostMapping
    public ResponseEntity<?> saveProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile){

        try {
            Product newProduct = productService.addProduct(product, imageFile);
            return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
        }catch (Exception ex){
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id){
        Product product = productService.getProductById(id);
        if(product != null){
            return new ResponseEntity<>(product, HttpStatus.FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable Long id){
        Product product = productService.getProductById(id);
        byte[] imageFile = product.getImageData();


        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id,
                                                @RequestPart("product") Product product,
                                                @RequestPart("imageFile") MultipartFile imageFile) throws IOException {

//        Product updateProduct = productService.updateProduct(id, product, imageFile);


        Product updateProduct = productService.getProductById(id);

        if(updateProduct != null){
            productService.updateProductById(updateProduct,imageFile);
            return new ResponseEntity<>("UPDATED!", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Error to Update", HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        Product product = productService.getProductById(id);
        if(product != null){
            productService.deleteProductById(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Product Not Found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<Object[]> searchProducts(@RequestParam(name = "keyword") String keyword){
        log.info("Search: {}", keyword);
        Object[] products = productService.searchProducts(keyword);



        return new ResponseEntity<>(products, HttpStatus.OK);

    }


}
