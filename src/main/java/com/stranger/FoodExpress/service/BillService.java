package com.stranger.FoodExpress.service;

import java.util.List;


import com.stranger.FoodExpress.exception.BillException;
import com.stranger.FoodExpress.model.Bill;
import com.stranger.FoodExpress.model.BillDto;

public interface BillService {
	
	public BillDto addBill(Bill bill) throws BillException;

	public com.stranger.FoodExpress.model.Bill updateBill(Bill bill) throws BillException;

	public com.stranger.FoodExpress.model.Bill removeBill(Integer bid) throws BillException;

	public com.stranger.FoodExpress.model.Bill viewBill(Integer bid) throws BillException;

	public List<Bill> viewAllBills(String startDate, String endDate) throws BillException;
	
	public Double CalculateTotalCost(Integer id)throws BillException;
	
	

}
