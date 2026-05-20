package org.example.it211_session05_bai4.repository;

import org.example.it211_session05_bai4.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
