package org.example.ecommercespringite.repository;

import org.example.ecommercespringite.domain.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine, Integer> {
}