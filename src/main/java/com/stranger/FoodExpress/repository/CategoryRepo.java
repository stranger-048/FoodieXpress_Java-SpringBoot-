package com.stranger.FoodExpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stranger.FoodExpress.model.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer> {

	
}
