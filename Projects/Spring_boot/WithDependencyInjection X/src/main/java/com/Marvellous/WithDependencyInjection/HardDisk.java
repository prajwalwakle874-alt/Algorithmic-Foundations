package com.Marvellous.WithDependencyInjection;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

@Component
public class HardDisk
{
    public String GetHarddisk()
    {
        return "HardDisk of 512 GB";
    }
}
