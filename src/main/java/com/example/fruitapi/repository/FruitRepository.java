package com.example.fruitapi.repository;
import com.example.fruitapi.model.Fruit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FruitRepository extends JpaRepository<Fruit, Long> {
    List<Fruit> findByDeletedAtIsNull();
}