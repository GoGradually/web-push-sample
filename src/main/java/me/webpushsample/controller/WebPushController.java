package me.webpushsample.controller;

import me.webpushsample.controller.dto.PushSubscriptionRequest;
import me.webpushsample.controller.dto.VapidPublicKey;
import me.webpushsample.domain.Subscription;
import me.webpushsample.service.WebPushService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/push")
public class WebPushController {

    private final WebPushService webPushService;
    @Value("${vapid.key.public}")
    private String VAPID_PUBLIC_KEY;

    public WebPushController(WebPushService webPushService) {
        this.webPushService = webPushService;
    }

    @PostMapping("/subscribe")
    public void subscribe(@RequestBody PushSubscriptionRequest subscriptionRequest) {
        webPushService.subscribe(new Subscription(
                subscriptionRequest.getEndpoint(),
                subscriptionRequest.getKeys().get("p256dh"),
                subscriptionRequest.getKeys().get("auth")
        ));
    }

    @GetMapping("/vapidPublicKey")
    public VapidPublicKey getVapidPublicKey() {
        return new VapidPublicKey(VAPID_PUBLIC_KEY);
    }
}
