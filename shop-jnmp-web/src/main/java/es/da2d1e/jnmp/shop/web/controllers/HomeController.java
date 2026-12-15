package es.da2d1e.jnmp.shop.web.controllers;

import es.da2d1e.jnmp.shop.common.services.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {

    private final TestService testService;

    public HomeController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/")
    public String home() {
        testService.test();
        return "home";
    }
}