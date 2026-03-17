package org.example.springwebMVC.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Setter
@Getter
@Data
public class UserModel {

    private Integer userId;
    private String name;
    private String email;
    private String mobile;
    private String userName;
    private String password;
    private Set<RoleModel> roleSet = new HashSet<>();
    private String selectedRole; // To capture the selected role during registration/login

    @Override
    public String toString() {
        return "UserModel{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", roleSet=" + roleSet +
                ", selectedRole='" + selectedRole + '\'' +
                '}';
    }
}
