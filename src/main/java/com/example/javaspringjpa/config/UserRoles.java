package com.example.javaspringjpa.config;

import java.util.Set;

import static com.example.javaspringjpa.config.UserPermissions.*;

public enum UserRoles {

    ADMIN(Set.of(STUDENT_READ, STUDENT_WRITE, COURSE_WRITE, COURSE_READ)),
    STUDENT(Set.of(STUDENT_READ, STUDENT_WRITE));

    private Set<UserPermissions> permissions;

    UserRoles(Set<UserPermissions> permissions) {
        this.permissions = permissions;
    }



    public Set<UserPermissions> getPermissions() {
        return permissions;
    }
}
