package com.Marvellous.WithDependencyInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{

    public HardDisk hobj;
    public RAM robj;

    @Autowired
    public Laptop(HardDisk h, RAM r)
    {
        this.hobj = h;
        this.robj = r;
    }

    @GetMapping("PurchaseLaptop")
    public String GetLaptop()
    {
        String str1 = hobj.GetHarddisk();
        String str2 = robj.GetRAM();

        return "Laptop contains " + str1 + " and " + str2;
    }
}
