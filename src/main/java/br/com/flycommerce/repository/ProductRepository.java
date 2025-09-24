package br.com.flycommerce.repository;

import br.com.flycommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@org.springframework.stereotype.Repository
public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    public List<Product> findByBrand(String brand);

    @Query("SELECT p.name, p.description, p.brand, p.category FROM Product p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword,'%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword,'%')) OR " +
            "LOWER(p.brand)  LIKE LOWER(CONCAT('%', :keyword,'%')) OR " +
            "LOWER(p.category)  LIKE LOWER(CONCAT('%', :keyword,'%'))"
    )
    public Object[] searchProducts(String keyword);

}