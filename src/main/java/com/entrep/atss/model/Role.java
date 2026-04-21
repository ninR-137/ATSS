package com.entrep.atss.model;

import java.util.Set;

import lombok.Getter;

@Getter
public enum Role {
    MANAGER(Set.of(Permissions.TASK_READ, Permissions.TASK_WRITE, Permissions.TASK_DELETE)),
    EMPLOYEE(Set.of(Permissions.TASK_READ, Permissions.TASK_WRITE));

    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }
}
