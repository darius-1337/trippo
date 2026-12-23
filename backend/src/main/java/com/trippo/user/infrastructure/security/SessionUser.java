package com.trippo.user.infrastructure.security;

import java.io.Serializable;

public record SessionUser(Long id, String name, String email) implements Serializable {
}
