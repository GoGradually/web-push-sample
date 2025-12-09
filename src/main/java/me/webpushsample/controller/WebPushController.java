package me.webpushsample.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/push")
public class WebPushController {

    @PostMapping("/subscribe")
    public void subscribe() {}
}
