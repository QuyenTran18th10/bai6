package phattrienungdungj2ee.bai5.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import phattrienungdungj2ee.bai5.model.Product;

public interface CategoryRepository extends JpaRepository<Product, Integer> {
}
