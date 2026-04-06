package com.example.demo.util;

import com.example.demo.model.Role;

public class RoleValidator {

    public static void checkAccess(Role role, String action) {

        if (role == Role.VIEWER && !action.equals("READ")) {
            throw new RuntimeException("Viewer cannot modify data");
        }

        if (role == Role.ANALYST && action.equals("DELETE")) {
            throw new RuntimeException("Analyst cannot delete");
        }
    }
}