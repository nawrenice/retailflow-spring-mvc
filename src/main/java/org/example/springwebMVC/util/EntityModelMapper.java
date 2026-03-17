package org.example.springwebMVC.util;

import org.example.springwebMVC.entity.Role;
import org.example.springwebMVC.entity.User;
import org.example.springwebMVC.model.RoleModel;
import org.example.springwebMVC.model.UserModel;

import java.util.Set;
import java.util.stream.Collectors;

public class EntityModelMapper {

    // Convert User entity to UserModel
    public static UserModel toModel(User user) {
        if (user == null) {
            return null;
        }

        UserModel userModel = new UserModel();
        userModel.setUserId(user.getUserId());
        userModel.setName(user.getName());
        userModel.setEmail(user.getEmail());
        userModel.setMobile(user.getMobile());
        userModel.setUserName(user.getUserName());
        userModel.setPassword(user.getPassword());

//        userModel.setRoleSet(user.getRoleSet().stream()
//                .map(role -> new RoleModel(role.getRoleId(), role.getRoleName()))
//                .collect(Collectors.toSet()));
//        return userModel;

        for(Role role: user.getRoleSet()){
            RoleModel roleModel = new RoleModel();
            roleModel.setRoleName(role.getRoleName());
            roleModel.setRoleId(role.getRoleId());
           userModel.getRoleSet().add(roleModel);
        }

        return userModel;
    }

    // Convert UserModel to User entity
    public static User toEntity(UserModel userModel) {
        if (userModel == null) {
            return null;
        }

        User user = new User();
        user.setUserId(userModel.getUserId());
        user.setName(userModel.getName());
        user.setEmail(userModel.getEmail());
        user.setMobile(userModel.getMobile());
        user.setUserName(userModel.getUserName());
        user.setPassword(userModel.getPassword());

        // Convert RoleModels to Role entities
        Set<Role> roles = userModel.getRoleSet().stream()
                .map(EntityModelMapper::toRole)
                .collect(Collectors.toSet());

        user.setRoleSet(roles);

        return user;
    }

    // Helper method to convert Role to RoleModel
    public static RoleModel toRoleModel(Role role) {
        if (role == null) {
            return null;
        }

        RoleModel roleModel = new RoleModel();
        roleModel.setRoleId(role.getRoleId());
        roleModel.setRoleName(role.getRoleName());

        return roleModel;
    }

    // Helper method to convert RoleModel to Role
    public static Role toRole(RoleModel roleModel) {
        if (roleModel == null) {
            return null;
        }

        Role role = new Role();
        role.setRoleId(roleModel.getRoleId());
        role.setRoleName(roleModel.getRoleName());

        return role;
    }
}
