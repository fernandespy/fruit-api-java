package com.example.fruitapi.crawler;
import com.example.fruitapi.model.Fruit;
import com.example.fruitapi.repository.FruitRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class FruitCrawler {
    private final FruitRepository repository;
    public FruitCrawler(FruitRepository repository) { this.repository = repository; }
    public void loadFruits() throws Exception {
        String url = "https://www.fruityvice.com/api/fruit/all";
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(url, String.class);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode fruits = mapper.readTree(response);
        for (JsonNode node : fruits) {
            Fruit fruit = new Fruit();
            fruit.setId(node.get("id").asLong());
            fruit.setName(node.get("name").asText());
            fruit.setFamily(node.get("family").asText());
            fruit.setGenus(node.get("genus").asText());
            fruit.setOrderName(node.get("order").asText());
            fruit.setCarbohydrates(node.get("nutritions").get("carbohydrates").asDouble());
            fruit.setProtein(node.get("nutritions").get("protein").asDouble());
            fruit.setFat(node.get("nutritions").get("fat").asDouble());
            fruit.setCalories(node.get("nutritions").get("calories").asDouble());
            fruit.setSugar(node.get("nutritions").get("sugar").asDouble());
            repository.save(fruit);
        }
    }
}