package com.Pipeline.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pipeline")
public class PipelineCntroller {

    @GetMapping("/get")
    public String CheckPipeline(){
        return "Welcome to Pipeline World";
    }
}
