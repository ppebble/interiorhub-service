package com.interiorhub.controller.portfolio;

import com.interiorhub.entity.portfolio.PortfolioItem;
import com.interiorhub.service.portfolio.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolios")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {
    private final PortfolioService portfolioService;

    @GetMapping
    public ResponseEntity<List<PortfolioItem>> getAllPortfolios() {
        return ResponseEntity.ok(portfolioService.getAllPortfolios());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<PortfolioItem>> getPortfoliosByCategory(
            @PathVariable String category) {
        return ResponseEntity.ok(portfolioService.getPortfoliosByCategory(category));
    }

    @GetMapping("/style/{style}")
    public ResponseEntity<List<PortfolioItem>> getPortfoliosByStyle(
            @PathVariable String style) {
        return ResponseEntity.ok(portfolioService.getPortfoliosByStyle(style));
    }

    @GetMapping("/search")
    public ResponseEntity<List<PortfolioItem>> searchPortfolios(
            @RequestParam String keyword) {
        return ResponseEntity.ok(portfolioService.searchPortfolios(keyword));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        return ResponseEntity.ok(portfolioService.getAllCategories());
    }

    @GetMapping("/styles")
    public ResponseEntity<List<String>> getAllStyles() {
        return ResponseEntity.ok(portfolioService.getAllStyles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PortfolioItem> getPortfolioById(@PathVariable Long id) {
        return ResponseEntity.ok(portfolioService.getPortfolioById(id));
    }

    @PostMapping
    public ResponseEntity<PortfolioItem> createPortfolio(
            @RequestBody PortfolioItem portfolioItem) {
        return ResponseEntity.ok(portfolioService.createPortfolio(portfolioItem));
    }
}