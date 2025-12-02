package com.Ecom.ShoppingSite.dto;

import com.Ecom.ShoppingSite.model.UserModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginValidatedData {

    private String message;
    private UserModel user;

}
