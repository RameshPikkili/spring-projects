package org.example.springbootcart.repo;

import org.example.springbootcart.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRep extends JpaRepository<Product , Integer> {
}
