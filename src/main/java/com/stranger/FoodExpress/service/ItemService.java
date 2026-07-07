package com.stranger.FoodExpress.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.stranger.FoodExpress.exception.ItemNotFoundException;
import com.stranger.FoodExpress.exception.RestaurantException;
import com.stranger.FoodExpress.model.Category;
import com.stranger.FoodExpress.model.Item;
import com.stranger.FoodExpress.model.Restaurant;

public interface ItemService {

	public Item addItem(Item item) throws ItemNotFoundException;
	
	public Item updateItem(Item item) throws ItemNotFoundException;
	
	public Item viewItem (Integer itemId) throws ItemNotFoundException;
	
	public Item removeItem(Integer itemId) throws ItemNotFoundException;
	
	public List<Item> viewAllItemsByCategory(Category category) throws ItemNotFoundException;
	
	public List<Item> viewAllItemsByRetaurant(Restaurant restaurant) throws ItemNotFoundException,RestaurantException;
	
	public List<Item> viewAllItemsByName(String name) throws ItemNotFoundException;
 	
}
