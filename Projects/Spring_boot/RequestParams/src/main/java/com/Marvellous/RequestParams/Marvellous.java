package com.Marvellous.RequestParams;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Marvellous
{
    @GetMapping("/Add")
    public int Addition
            (
            @RequestParam("A") int No1,
            @RequestParam("B") int No2
            )
    {
        int Ans = 0;
        Ans = No1 + No2;
        return Ans;
    }
}
