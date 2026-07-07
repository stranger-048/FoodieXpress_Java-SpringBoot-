package com.stranger.FoodExpress.service;

import java.util.List;

import com.stranger.FoodExpress.exception.RestaurantException;
import com.stranger.FoodExpress.model.Address;
import com.stranger.FoodExpress.model.Restaurant;

public interface RestaurantService {
	
	public Restaurant addRestaurant(Restaurant res) throws RestaurantException;
	
	public Restaurant updateRestaurant(Restaurant res) throws RestaurantException;
	
	public Restaurant viewRestaurant(Integer resId) throws RestaurantException;
	
	public List<Restaurant> viewNearByRestaurant(Address address) throws RestaurantException;
	
	public List<Restaurant> viweRestaurantByItemName(String itemName) throws RestaurantException;
	
	

}
