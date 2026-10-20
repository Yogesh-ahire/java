package com.basicAuth.model;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permission.DATA_READ, Permission.DATA_WRITE, Permission.DATA_DELETE)),
    USER(Set.of(Permission.DATA_READ));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }
}
