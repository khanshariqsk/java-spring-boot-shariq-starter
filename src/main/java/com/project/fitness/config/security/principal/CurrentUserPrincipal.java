package com.project.fitness.config.security.principal;

import java.io.Serializable;
import java.util.List;

public record CurrentUserPrincipal(String userId, String email, List<String> roles) implements Serializable {
}
