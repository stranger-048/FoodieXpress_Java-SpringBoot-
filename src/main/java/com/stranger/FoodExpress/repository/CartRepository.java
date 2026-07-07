package com.stranger.FoodExpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stranger.FoodExpress.model.Customer;
import com.stranger.FoodExpress.model.FoodCart;

@Repository
public interface CartRepository extends JpaRepository<FoodCart, Integer> {

	public FoodCart findByCustomer(Customer customer);
	
}
