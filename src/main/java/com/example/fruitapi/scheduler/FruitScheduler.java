package com.example.fruitapi.scheduler;
import com.example.fruitapi.crawler.FruitCrawler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
@Component
public class FruitScheduler {
    private final FruitCrawler crawler;
    public FruitScheduler(FruitCrawler crawler) { this.crawler = crawler; }
    @Scheduled(cron = "0 0 0 * * ?")
    public void fetchFruitsDaily() throws Exception { crawler.loadFruits(); }
}