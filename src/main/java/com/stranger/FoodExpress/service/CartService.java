package com.stranger.FoodExpress.service;


import com.stranger.FoodExpress.exception.FoodCartException;
import com.stranger.FoodExpress.model.FoodCart;
import com.stranger.FoodExpress.model.Item;

public interface CartService {
	
	public FoodCart addItemToCart(FoodCart foodCart, Item item) throws FoodCartException;

	public FoodCart increaseQuantityOfItem(FoodCart foodCart, Item item, Integer quantity) throws FoodCartException;
	
	public FoodCart reduceQuantityOfItem(FoodCart foodCart, Item item, Integer quantity) throws FoodCartException;
	
	public FoodCart removeItemFromCart(FoodCart foodCart, Item item) throws FoodCartException;
	
	public FoodCart clearCart(FoodCart foodCart) throws FoodCartException;
	
}
