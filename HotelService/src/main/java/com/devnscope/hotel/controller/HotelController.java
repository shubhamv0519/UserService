package com.devnscope.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devnscope.hotel.entities.Hotel;
import com.devnscope.hotel.service.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {

	@Autowired
	private HotelService hotelService;

	@PostMapping
	public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
		Hotel hotel1 = hotelService.create(hotel);
		return ResponseEntity.status(HttpStatus.CREATED).body(hotel1);
	}
	//@GetMapping("userId")

	@GetMapping("/{hotelId}")
	public ResponseEntity<Hotel> singleHotel(@PathVariable String hotelId){
		Hotel user = 	hotelService.get(hotelId);
		return ResponseEntity.ok(user);
	}

	@GetMapping
	public ResponseEntity<List<Hotel>> getAllUsers(){
		List<Hotel>	allHotel = hotelService.getAll();
		return ResponseEntity.ok(allHotel);
	}


}
