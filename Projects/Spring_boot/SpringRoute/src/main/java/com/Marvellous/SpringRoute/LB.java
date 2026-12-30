package com.Marvellous.SpringRoute;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LB
{
    @GetMapping("LBBatch")
    public String DisplayLB()
    {
        return "LB Batch Is Programming Oriented";
    }
}
