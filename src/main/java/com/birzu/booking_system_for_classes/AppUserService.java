package com.birzu.booking_system_for_classes;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService
{
    private final AppUserRepository appUserRepository;

    public AppUserService(AppUserRepository appUserRepository)
    {
        this.appUserRepository = appUserRepository;
    }

    public List<AppUser> findAllUsers()
    {
        return appUserRepository.findAll();
    }

    public AppUser createAppUser(AppUser appUser)
    {
        return appUserRepository.save(appUser);
    }

    public AppUser findUserByUsername(String username)
    {
        return appUserRepository.findByUsername(username).orElse(null);
    }
}
