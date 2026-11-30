package dev.blog.service;

import dev.blog.enums.UserRole;
import dev.blog.entity.User;
import dev.blog.exception.ForbiddenException;
import dev.blog.service.interfaces.AuthenticationService;
import dev.blog.service.interfaces.AuthorizationService;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationServiceImpl implements AuthorizationService {

    private final AuthenticationService authenticationService;

    public AuthorizationServiceImpl(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Override
    public User getAuthenticatedUser() {
        return authenticationService.getAuthenticatedUser();
    }

    @Override
    public boolean isOwner(User resourceOwner) {
        return isOwner(resourceOwner, getAuthenticatedUser());
    }

    @Override
    public boolean isAdmin() {
        return isAdmin(getAuthenticatedUser());
    }

    @Override
    public void validateOwner(User resourceOwner) {
        if (!isOwner(resourceOwner)) {
            notAllowed();
        }
    }

    @Override
    public void validateAdmin() {
        if (!isAdmin()) {
            throw new ForbiddenException(
                    "Administrator privileges required");
        }
    }

    @Override
    public void validateOwnerOrAdmin(User resourceOwner) {
        User authenticatedUser = getAuthenticatedUser();
        if (!isOwner(resourceOwner, authenticatedUser)
                && !isAdmin(authenticatedUser)) {
            notAllowed();
        }
    }

    private boolean isOwner(User resourceOwner, User authenticatedUser) {
        return resourceOwner.getId().equals(authenticatedUser.getId());
    }

    private boolean isAdmin(User authenticatedUser) {
        return authenticatedUser.getRole() == UserRole.ADMIN;
    }

    private static void notAllowed() {
        throw new ForbiddenException(
                "You are not allowed to modify this resource");
    }

}