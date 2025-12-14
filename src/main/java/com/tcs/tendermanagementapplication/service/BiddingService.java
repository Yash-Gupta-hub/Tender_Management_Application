package com.tcs.tendermanagementapplication.service;

import com.tcs.tendermanagementapplication.exception.CustomException;
import com.tcs.tendermanagementapplication.model.BiddingModel;
import com.tcs.tendermanagementapplication.model.UserModel;
import com.tcs.tendermanagementapplication.repository.BiddingRepo;
import com.tcs.tendermanagementapplication.security.JwtUtility;
import io.jsonwebtoken.Jwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.RecursiveTask;

@Service
public class BiddingService {

    @Autowired
    JwtUtility jwtUtility;

    @Autowired
    LoginService loginService;

    @Autowired
    UserService userService;

    @Autowired
    BiddingRepo biddingRepo;

     public ResponseEntity<Object> addBidding(String username, BiddingModel biddingModel) {

         try {
             UserModel userModel = userService.getUserByEmail(username);
             if (userModel.getRoles().getRoleName() != "BIDDER") {
                 return ResponseEntity.status(HttpStatus.FORBIDDEN).body("UnAuthorized");
             }

             biddingModel.setBidderId(userModel.getUserId());
             biddingModel.setDateOfBidding(new SimpleDateFormat("dd/mm/yyyy").format(new Date()));

             BiddingModel saved = biddingRepo.save(biddingModel);

             return new ResponseEntity<>(saved, HttpStatus.CREATED);
         } catch (Exception e) {

         return  new ResponseEntity<>("Bad request", HttpStatus.BAD_REQUEST);
         }
     }

     public ResponseEntity<Object> getBidding(String username,double bidAmount){

         UserModel userModel = userService.getUserByEmail(username);/*
         if(userModel.getRoles().getRoleName() != "APPROVER"){

             return  new ResponseEntity<>("UnAuthorized", HttpStatus.BAD_REQUEST);
         }*/

         List<BiddingModel> biddingModels = biddingRepo.findByBidAmountGreaterThan(bidAmount);

         if(biddingModels.size()<0){

             return new ResponseEntity<>("No Bidding exist", HttpStatus.BAD_REQUEST);
         }

         return new ResponseEntity<>(biddingModels, HttpStatus.OK);
    }

     public ResponseEntity<Object> updateBidding(String username, int id,BiddingModel biddingModel){

         try{
             Optional<BiddingModel> biddingModelOptional = biddingRepo.findById(id);
             if(biddingModelOptional.isEmpty()){

                 return new ResponseEntity<>("No bidding exist with this id", HttpStatus.BAD_REQUEST);
             }

             BiddingModel biddingModel1 = biddingModelOptional.get();
             biddingModel1.setStatus(biddingModel.getStatus());

             BiddingModel biddingModel2 = biddingRepo.save(biddingModel1);
             return new ResponseEntity<>(biddingModel2, HttpStatus.CREATED);
         } catch (Exception e) {

             return new ResponseEntity<>("Update unseccessful", HttpStatus.BAD_REQUEST);
          }

     }


     public ResponseEntity<Object> deleteBidding(String username,int id){

         try {

             UserModel userModel = userService.getUserByEmail(username);
             if(userModel.getRoles().getRoleName()!= "APPROVER"){
                 return new ResponseEntity<>("UnAuthorized", HttpStatus.FORBIDDEN);
             }
             Optional<BiddingModel> biddingModelOptional = biddingRepo.findById(id);
             if(biddingModelOptional.isEmpty()){
                 return new ResponseEntity<>("Bidding does not exist", HttpStatus.BAD_REQUEST);
             }

             BiddingModel biddingModel = biddingModelOptional.get();
             biddingRepo.delete(biddingModel);
             return  new ResponseEntity<>("Successfully deleted", HttpStatus.OK);

         } catch (Exception e) {
             return  new ResponseEntity<>("Error while deleting", HttpStatus.BAD_REQUEST);

         }

     }

}
