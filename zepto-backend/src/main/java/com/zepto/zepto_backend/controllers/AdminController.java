package com.zepto.zepto_backend.controllers;

import com.zepto.zepto_backend.dtos.InviteAdminRequestBody;
import com.zepto.zepto_backend.exceptions.UnAuthorizedException;
import com.zepto.zepto_backend.exceptions.UserNotFoundException;
import com.zepto.zepto_backend.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @PostMapping("/invite")
    public ResponseEntity inviteAdmin(@RequestBody InviteAdminRequestBody inviteAdminRequestBody,
                                      @RequestParam UUID userId){
        try{
            adminService.inviteAdmin(inviteAdminRequestBody, userId);
            return new ResponseEntity("Mail Sent Successfully", HttpStatus.CREATED);
        }catch(UserNotFoundException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }catch(UnAuthorizedException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/invite/accept/{userID}")
    public ResponseEntity acceptInvite(@PathVariable UUID userID){
        // Will call adminService -> To update the status of the user which is mapped to this userID
        try{
            adminService.acceptInvite(userID);
            return new ResponseEntity("User accepted the invite successfully !!", HttpStatus.CREATED);
        }catch (UserNotFoundException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
