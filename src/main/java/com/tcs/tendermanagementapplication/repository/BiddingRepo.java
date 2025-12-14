package com.tcs.tendermanagementapplication.repository;

import com.tcs.tendermanagementapplication.model.BiddingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BiddingRepo extends JpaRepository<BiddingModel, Integer> {
    List<BiddingModel> findByBidAmountGreaterThan(double bidAmount);
}
