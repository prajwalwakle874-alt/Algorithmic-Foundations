package com.Marvellous.SpringRoute;

import org.springframework.web.bind.annotation.GetMapping;

public class PPA
{
    @GetMapping("PPABatch")
    public String Display()
    {
        return "PPA Is The Foundation Batch";
    }
}
