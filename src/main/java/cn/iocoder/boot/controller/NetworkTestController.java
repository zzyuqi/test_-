package cn.iocoder.boot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class NetworkTestController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/examples")
    public String examples() {
        return "examples";
    }

    @GetMapping("/examples.html")
    public String examplesHtml() {
        return "examples";
    }
}