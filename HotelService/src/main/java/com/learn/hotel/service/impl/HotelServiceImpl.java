package com.learn.hotel.service.impl;

import com.learn.hotel.entites.Hotel;
import com.learn.hotel.exception.ResourceNotFoundException;
import com.learn.hotel.repositories.HotelRepositories;
import com.learn.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepositories hotelRepositories;

    @Override
    public Hotel create(Hotel hotel) {
        String randomId = UUID.randomUUID().toString();
        hotel.setId(randomId);
        return hotelRepositories.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepositories.findAll();
    }

    @Override
    public Hotel get(String id) {
        return hotelRepositories.findById(id).orElseThrow(()-> new ResourceNotFoundException("Hotel with given id not found !!"));
    }
}
