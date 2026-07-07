package com.stranger.FoodExpress.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stranger.FoodExpress.model.FoodCart;
import com.stranger.FoodExpress.model.OrderDetails;


@Repository
public interface OrderDetailRepo extends JpaRepository<OrderDetails, Integer>{
	
	public List<OrderDetails >findByCart(FoodCart cart);

}
