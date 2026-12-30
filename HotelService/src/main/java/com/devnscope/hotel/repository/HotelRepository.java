package com.devnscope.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devnscope.hotel.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String>{

}
