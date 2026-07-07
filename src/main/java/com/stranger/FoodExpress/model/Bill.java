package com.stranger.FoodExpress.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Entity
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Bill {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer billId;
	
	private LocalDateTime billDate;
	
	@OneToOne(cascade =  CascadeType.ALL)
	private OrderDetails order;
	
	private Integer totalItem;
	
	private Double totalCost;
	
	

}
