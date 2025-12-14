package com.tcs.tendermanagementapplication.controller;


import com.tcs.tendermanagementapplication.model.BiddingModel;
import com.tcs.tendermanagementapplication.security.JwtUtility;
import com.tcs.tendermanagementapplication.service.BiddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bidding")
public class BiddingController {

    @Autowired
    BiddingService biddingService;

    @Autowired
    JwtUtility jwtUtility;


    @PostMapping("/add")
    public ResponseEntity<Object> addBidding(@RequestHeader("Authorization") String token, @RequestBody BiddingModel biddingModel){

        String token1 = token.substring(7);
        String username = jwtUtility.extractUsername(token1);


        return  biddingService.addBidding(username, biddingModel);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> getBidding(@RequestHeader("Authorization") String token, @RequestParam double bidAmount){
        String token1 = token.substring(7);
        String username = jwtUtility.extractUsername(token1);


        return  biddingService.getBidding(username, bidAmount);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Object> updateBidding(@RequestHeader("Authorization") String token, @PathVariable int id, @RequestBody BiddingModel biddingModel){

        String token1 = token.substring(7);
        String username = jwtUtility.extractUsername(token1);

        return  biddingService.updateBidding(username, id, biddingModel);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteBidding(@RequestHeader("Authorization") String token, @PathVariable int id){
        String token1 = token.substring(7);
        String username = jwtUtility.extractUsername(token1);

        return  biddingService.deleteBidding(username, id);
    }

}
