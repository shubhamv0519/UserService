package com.devnscope.hotel.service;

import java.util.List;

import com.devnscope.hotel.entities.Hotel;

public interface HotelService {
	
	Hotel create(Hotel hotel);
	List<Hotel> getAll();
	Hotel get(String id);
	

}
