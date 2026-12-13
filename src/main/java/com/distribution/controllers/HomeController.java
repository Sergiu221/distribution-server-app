package com.distribution.controllers;

import com.distribution.dtos.HomeDto;
import com.distribution.services.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
public class HomeController {
    @Autowired
    private HomeService homeService;

    @GetMapping("/home")
    public HomeDto getHomeView() {
        return homeService.getHomeView();
    }
}
