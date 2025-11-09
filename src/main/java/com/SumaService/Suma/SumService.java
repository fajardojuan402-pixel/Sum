package com.SumaService.Suma;


import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/sum")
public class SumService {

    @PostMapping
    public Double sum(@RequestBody Map<String, Double> Request){
        Double result = Request.get("num1")+Request.get("num2");
        System.out.println(" Nodo fue utilizado. Resultado: " + result);
        return result;
    }
}
