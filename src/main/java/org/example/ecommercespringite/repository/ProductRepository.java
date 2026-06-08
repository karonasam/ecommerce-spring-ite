package org.example.ecommercespringite.repository;

import org.example.ecommercespringite.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    boolean existsByName(String name);

}
