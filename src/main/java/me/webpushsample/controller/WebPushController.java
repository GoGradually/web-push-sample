package me.webpushsample.controller;

import lombok.extern.slf4j.Slf4j;
import me.webpushsample.controller.dto.PushSubscriptionRequest;
import me.webpushsample.controller.dto.VapidPublicKey;
import me.webpushsample.domain.Subscription;
import me.webpushsample.service.WebPushService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

@Slf4j
@RestController
@RequestMapping("/push")
public class WebPushController {

    private final WebPushService webPushService;

    public WebPushController(WebPushService webPushService) {
        this.webPushService = webPushService;
    }

    @PostMapping("/subscribe")
    public void subscribe(@RequestBody PushSubscriptionRequest subscriptionRequest) {
        log.info("Subscribing to webpush subscription {}", subscriptionRequest);
        webPushService.subscribe(new Subscription(
                subscriptionRequest.getEndpoint(),
                subscriptionRequest.getKeys().get("p256dh"),
                subscriptionRequest.getKeys().get("auth")
        ));
    }

    @GetMapping("/vapidPublicKey")
    public VapidPublicKey getVapidPublicKey() {
        return new VapidPublicKey(webPushService.getVapidPublicKey());
    }

    @PostMapping("/send")
    public void sendPushMessage(@RequestBody String message) throws Exception {
        log.info("Sending push message: {}", message);
        webPushService.send(message);

    }
}
