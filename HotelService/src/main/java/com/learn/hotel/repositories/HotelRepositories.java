package com.learn.hotel.repositories;

import com.learn.hotel.entites.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepositories extends JpaRepository<Hotel,String> {


}
