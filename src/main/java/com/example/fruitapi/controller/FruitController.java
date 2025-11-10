package com.example.fruitapi.controller;
import com.example.fruitapi.model.Fruit;
import com.example.fruitapi.repository.FruitRepository;
import com.example.fruitapi.crawler.FruitCrawler;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/fruits")
public class FruitController {
    private final FruitRepository repository;
    private final FruitCrawler crawler;
    public FruitController(FruitRepository repository, FruitCrawler crawler) {
        this.repository = repository;
        this.crawler = crawler;
    }
    @GetMapping("/load")
    public Map<String, String> loadFruits() throws Exception {
        crawler.loadFruits();
        return Map.of("message", "Fruits loaded successfully");
    }
    @GetMapping
    public List<Fruit> getAllFruits() { return repository.findByDeletedAtIsNull(); }
    @GetMapping("/report-sugar")
    public Map<String, Object> sugarReport() {
        List<Fruit> fruits = repository.findByDeletedAtIsNull();
        var high = fruits.stream().filter(f -> f.getSugar() >= 10).collect(Collectors.toList());
        var low = fruits.stream().filter(f -> f.getSugar() < 10).collect(Collectors.toList());
        return Map.of("high_sugar", high, "low_sugar", low, "total_high_sugar", high.size(), "total_low_sugar", low.size());
    }
    @GetMapping("/{id}")
    public Object getFruit(@PathVariable Long id) {
        return repository.findById(id)
                .map(f -> f.getDeletedAt() == null ? f : Map.of("Fruit was deleted_at", f.getDeletedAt()))
                .orElse(Map.of("error", "Fruit not found"));
    }
    @GetMapping("/delete/{id}")
    public Map<String, String> deleteFruit(@PathVariable Long id) {
        return repository.findById(id).map(fruit -> {
            if (fruit.getDeletedAt() != null) {
                return Map.of("Fruit already deleted", fruit.getDeletedAt().toString());
            }
            fruit.setDeletedAt(java.time.LocalDateTime.now());
            repository.save(fruit);
            return Map.of("message", "Fruit deleted successfully");
        }).orElse(Map.of("error", "Fruit not found"));
    }
}