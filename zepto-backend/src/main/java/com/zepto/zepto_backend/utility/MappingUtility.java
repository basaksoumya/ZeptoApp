package com.zepto.zepto_backend.utility;

import com.zepto.zepto_backend.dtos.ConsumerRequestBody;
import com.zepto.zepto_backend.dtos.InviteAdminRequestBody;
import com.zepto.zepto_backend.enums.UserStatus;
import com.zepto.zepto_backend.enums.UserType;
import com.zepto.zepto_backend.models.Location;
import com.zepto.zepto_backend.models.User;
import org.springframework.stereotype.Component;

@Component
public class MappingUtility {

    public User mapConsumerRBToUser(ConsumerRequestBody consumerRequestBody){
        User user = new User();
        user.setUserType(UserType.CONSUMER.toString());
        user.setUserName(consumerRequestBody.getUserName());
        user.setEmail(consumerRequestBody.getEmail());
        user.setPassword(consumerRequestBody.getPassword());
        user.setPhoneNumber(consumerRequestBody.getPhoneNumber());
        user.setEmail(consumerRequestBody.getEmail());
        user.setStatus(UserStatus.ACTIVE.toString());
        return user;
    }

    public Location mapConsumerRBToLocation(ConsumerRequestBody consumerRequestBody,
                                            User user){
        Location location = new Location();
        location.setCity(consumerRequestBody.getCity());
        location.setCountry(consumerRequestBody.getCountry());
        location.setPrimary(consumerRequestBody.isPrimary());
        location.setUser(user);
        location.setAddressLine1(consumerRequestBody.getAddressLine1());
        location.setAddressLine2(consumerRequestBody.getAddressLine2());
        location.setAddressLine3(consumerRequestBody.getAddressLine3());
        location.setPinCode(consumerRequestBody.getPinCode());
        location.setState(consumerRequestBody.getState());

        return location;
    }

    public User mapInviteAdminToUser(InviteAdminRequestBody inviteAdminRequestBody, String userType){
        User user = new User();
        user.setStatus(UserStatus.INACTIVE.toString());
        if(userType.equals(UserType.WAREHOUSE_ADMIN.toString())){
            user.setUserType(UserType.WAREHOUSE_ADMIN.toString());
        }else{
            user.setUserType(UserType.ZEPTO_APP_ADMIN.toString());
        }
        user.setUserName(inviteAdminRequestBody.getUserName());
        user.setPassword("TempPass123");
        user.setPhoneNumber(inviteAdminRequestBody.getPhoneNumber());
        user.setEmail(inviteAdminRequestBody.getEmail());
        return user;
    }

}
