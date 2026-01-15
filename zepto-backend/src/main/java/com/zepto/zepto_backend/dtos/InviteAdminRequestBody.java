package com.zepto.zepto_backend.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class InviteAdminRequestBody {
    private String userName;
    private String email;
    private Long phoneNumber;
}
