package com.tcs.tendermanagementapplication.configuration;

import com.tcs.tendermanagementapplication.model.RoleModel;
import com.tcs.tendermanagementapplication.model.UserModel;
import com.tcs.tendermanagementapplication.repository.BiddingRepo;
import com.tcs.tendermanagementapplication.repository.RoleRepo;
import com.tcs.tendermanagementapplication.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    @Autowired
    RoleRepo roleRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    BiddingRepo biddingRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        RoleModel bidder = roleRepo.save(new RoleModel("BIDDER"));
        RoleModel approver = roleRepo.save(new RoleModel("APPROVER"));

        userRepo.save(new UserModel("bidder1", "companyOne", "bidder1@gmail.com", "bidder123$",bidder ));
        userRepo.save(new UserModel("bidder2", "companyTwo", "bidder2@gmail.com", "bidder234$$", bidder ));
        userRepo.save(new UserModel("approver", "defaultCompany", "approver@gmail.com", "approver123$", approver ));

        System.out.println("dataloading");
    }
}
