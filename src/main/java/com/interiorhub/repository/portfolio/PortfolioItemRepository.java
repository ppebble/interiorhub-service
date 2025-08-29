package com.interiorhub.repository.portfolio;

import com.interiorhub.entity.portfolio.PortfolioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PortfolioItemRepository extends JpaRepository<PortfolioItem, Long> {
    List<PortfolioItem> findByCategory(String category);
    List<PortfolioItem> findByStyle(String style);
    List<PortfolioItem> findByCategoryAndStyle(String category, String style);

    @Query("SELECT DISTINCT p.category FROM PortfolioItem p")
    List<String> findAllCategories();

    @Query("SELECT DISTINCT p.style FROM PortfolioItem p")
    List<String> findAllStyles();

    List<PortfolioItem> findByTagsContaining(String tag);

    @Query("SELECT p FROM PortfolioItem p WHERE " +
            "LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.tags) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<PortfolioItem> searchByKeyword(@Param("keyword") String keyword);
}