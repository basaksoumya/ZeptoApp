package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.dtos.InviteAdminRequestBody;
import com.zepto.zepto_backend.enums.UserStatus;
import com.zepto.zepto_backend.enums.UserType;
import com.zepto.zepto_backend.exceptions.UnAuthorizedException;
import com.zepto.zepto_backend.exceptions.UserNotFoundException;
import com.zepto.zepto_backend.models.User;
import com.zepto.zepto_backend.utility.MappingUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AdminService {

    @Autowired
    MappingUtility mappingUtility;
    @Autowired
    UserService userService;

    @Autowired
    MailService mailService;

    public void inviteAdmin(InviteAdminRequestBody inviteAdminRequestBody,
                            UUID userId){
        // Map InviteAdminReqBody -> User Object
       User maintUser = userService.getUserById(userId);
       if(maintUser == null){
           // if user we got as null that means the userId that we got is invalid.
           // If the ID is invalid then we need to throw some exception
           throw new UserNotFoundException(
                   String.format("User with id %s does not exist", userId.toString())
           );
       }
       if(!userService.isMaintUser(maintUser)){
           // Throw Exception
           // The user who is trying to hit the endpoint does not have access to hit
            throw new UnAuthorizedException(
                    String.format("User with id %s is not allowed to perform invite-admin operation")
            );
       }
       User admin =  mappingUtility.mapInviteAdminToUser(inviteAdminRequestBody, UserType.ZEPTO_APP_ADMIN.toString());
       admin = userService.saveUser(admin);
       // After saving the admin object inside the user table we should mail the admin.
       // So, to mail admin we require mailService
        mailService.sendMailToInviteAdmin(admin, maintUser.getUserName(), UserType.ZEPTO_APP_ADMIN.toString());
    }


    public void acceptInvite(UUID userID){
        User user = userService.getUserById(userID);
        if(user == null){
            throw new UserNotFoundException(String.format("User with id %s does not exist in system", userID.toString()));
        }
        user.setStatus(UserStatus.ACTIVE.toString());
        // We need to update this user changes in the database
        userService.updateUser(user);
    }
}
