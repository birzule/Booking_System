package com.birzu.booking_system_for_classes;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appusers")
public class AppUserController
{
    private final AppUserService appUserService;

    public  AppUserController(AppUserService appUserService)
    {
        this.appUserService = appUserService;
    }

    @GetMapping
    public List<AppUser> getAllAppUsers()
    {
        return this.appUserService.findAllUsers();
    }

    @PostMapping
    public AppUser createUser(@RequestBody AppUser appUser)
    {
        return appUserService.createAppUser(appUser);
    }

    @GetMapping("/{username}")
    public AppUser getAppUserByUsername(@PathVariable String username)
    {
        return appUserService.findUserByUsername(username);
    }
}
