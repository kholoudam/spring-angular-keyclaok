package org.kholoud.inventoryservice.repository;

import org.kholoud.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String>
{
}