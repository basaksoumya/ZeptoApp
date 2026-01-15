package com.zepto.zepto_backend.controllers;

import com.zepto.zepto_backend.dtos.InviteAdminRequestBody;
import com.zepto.zepto_backend.exceptions.UnAuthorizedException;
import com.zepto.zepto_backend.exceptions.UserNotFoundException;
import com.zepto.zepto_backend.service.WareHouseAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/warehouse-admin")
public class WareHouseAdminController {

    @Autowired
    WareHouseAdminService wareHouseAdminService;

    @PostMapping("/invite")
    public ResponseEntity inviteWareHouseAdmin(@RequestBody InviteAdminRequestBody inviteAdminRequestBody,
                                     @RequestParam UUID userId){
        // We are getting requestBody which containing WareHouseAdmin Details
        // We are getting userID -> And this userId belongs to the user who is inviting wareHouseAdmin
        try{
            wareHouseAdminService.inviteWareHouseAdmin(inviteAdminRequestBody, userId);
            return new ResponseEntity("Mail Sent Successfully", HttpStatus.CREATED);
        }catch(UserNotFoundException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }catch(UnAuthorizedException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
