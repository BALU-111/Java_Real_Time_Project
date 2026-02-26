package com.ashokit.miniproject3.bindingclasses;

import lombok.Data;

@Data
public class AccountActivate {
private String email;
private String tempPass;
private String newPass;
private String confirmPass;
}
