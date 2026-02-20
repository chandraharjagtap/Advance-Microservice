package com.learn.user.service.services.impl;

import com.learn.user.service.entities.Hotel;
import com.learn.user.service.entities.Rating;
import com.learn.user.service.entities.User;
import com.learn.user.service.exceptions.ResourceNotFoundException;
import com.learn.user.service.external.service.HotelService;
import com.learn.user.service.repositories.UserRepository;
import com.learn.user.service.services.UserService;
import com.netflix.discovery.converters.Auto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger= LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {

        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id is not found on sever !!" + userId));
//fetch rating by user id
        //http://localhost:8083/ratings/users/342abe65-8f25-412f-9dbf-c893dfebaa23
        Rating[] ratingsOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/"+user.getUserId(), Rating[].class);
        logger.info("Chandrahar {} ", ratingsOfUser);

        List<Rating> ratings = Arrays.stream(ratingsOfUser).toList();

        List<Rating> ratingList = ratings.stream().map(rating -> {
            //api call hotel service
            //http://localhost:8082/hotels/0b13fdb0-a195-4158-a6a8-03de07b813dd
           // ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
         //   Hotel hotel = forEntity.getBody();

            //using feign client

            Hotel hotel = hotelService.getHotel(rating.getHotelId());

         //   logger.info("check status code {}",forEntity.getStatusCode());

            //set the hotel to rating

            rating.setHotel(hotel);

            //return to rating
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingList);
        return user;
    }

    @Override
    public void delete(String userId) {

    }

    @Override
    public User updateUser(User user, String userId) {
        return null;
    }
}
