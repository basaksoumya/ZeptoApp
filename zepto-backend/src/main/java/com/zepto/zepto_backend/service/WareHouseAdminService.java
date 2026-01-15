package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.dtos.InviteAdminRequestBody;
import com.zepto.zepto_backend.enums.UserType;
import com.zepto.zepto_backend.exceptions.UnAuthorizedException;
import com.zepto.zepto_backend.exceptions.UserNotFoundException;
import com.zepto.zepto_backend.models.User;
import com.zepto.zepto_backend.utility.MappingUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WareHouseAdminService {

    @Autowired
    UserService userService;
    @Autowired
    MappingUtility mappingUtility;

    @Autowired
    MailService mailService;

    public void inviteWareHouseAdmin(InviteAdminRequestBody adminRequestBody,
                                     UUID userId){
        User user  = userService.getUserById(userId);
        if(user == null){
            throw new UserNotFoundException(String.format("User with id %s does not exist", userId.toString()));
        }
        if(userService.isMaintUser(user) == false && userService.isAppAdmin(user) == false){
            throw new UnAuthorizedException("User is not allowed to perform invite-warehouse-admin operation");
        }
        User wareHouseAdmin = mappingUtility.mapInviteAdminToUser(adminRequestBody, UserType.WAREHOUSE_ADMIN.toString());
        userService.saveUser(wareHouseAdmin);
        mailService.sendMailToInviteAdmin(wareHouseAdmin, user.getUserName(), UserType.WAREHOUSE_ADMIN.toString());
    }
}
