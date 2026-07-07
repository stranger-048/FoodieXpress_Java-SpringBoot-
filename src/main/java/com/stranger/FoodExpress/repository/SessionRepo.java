package com.stranger.FoodExpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stranger.FoodExpress.model.CurrentLoginSession;


@Repository
public interface SessionRepo extends JpaRepository<CurrentLoginSession, Integer>{

	public CurrentLoginSession findByUuid(String uuid);
	
}
