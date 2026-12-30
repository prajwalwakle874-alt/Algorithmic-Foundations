package com.Marvellous.Portel.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck
{
    @GetMapping("/")
    public String HomePage()
    {
        return "Wellcome to Marvellous Portel ";
    }
}
