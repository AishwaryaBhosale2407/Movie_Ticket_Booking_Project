package com.cdac.dto;

import com.cdac.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRespDto {

    private Long userId;

    private String name;

    private String email;

    private String phone;

    private Role role;

    private String status;
}
