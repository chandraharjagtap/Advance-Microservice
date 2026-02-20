package com.learn.user.service.controller;

import com.learn.user.service.entities.User;
import com.learn.user.service.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.log4j.Log4j;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired
    private UserService userService;

    Logger logger= LoggerFactory.getLogger(UserController.class);

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){

        User user1 = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    int retryCount=1;
    @GetMapping("/{userId}")
  //  @CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
   //  @Retry(name = "ratingHotelService",fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId){

        logger.info("RetryCount {} ",retryCount);
        retryCount++;

        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }

    //creating fallback method of service breaker

    public ResponseEntity<User> ratingHotelFallback(String userId, Exception ex){

        logger.info("Fallback is excute because service is down {} ", ex.getMessage());
        User user=new User();
        user.setName("dummy");
        user.setEmail("dummy@gmail.com");
        user.setAbout("this user is dummy because some service down");
        user.setUserId("12345");
        return new ResponseEntity<>(user,HttpStatus.OK);
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {

        List<User> allUser = userService.getAllUser();
        return ResponseEntity.ok(allUser);
    }
}
