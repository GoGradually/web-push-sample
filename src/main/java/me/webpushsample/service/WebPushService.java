package me.webpushsample.service;

import lombok.extern.slf4j.Slf4j;
import me.webpushsample.domain.Subscription;
import me.webpushsample.repository.SubscriptionRepository;
import nl.martijndwars.webpush.Encoding;
import nl.martijndwars.webpush.Notification;
import nl.martijndwars.webpush.PushService;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class WebPushService {
    @Value("${vapid.key.public}")
    public String VAPID_PUBLIC_KEY;
    private final SubscriptionRepository subscriptionRepository;
    private final PushService pushService;

    public WebPushService(SubscriptionRepository subscriptionRepository, PushService pushService) {
        this.subscriptionRepository = subscriptionRepository;
        this.pushService = pushService;
    }

    public void subscribe(Subscription subscription) {
        subscriptionRepository.save(subscription);
    }

    public String getVapidPublicKey() {
        return VAPID_PUBLIC_KEY;
    }

    public void send(String message) throws Exception{

        for (Subscription subscription : subscriptionRepository.findAll()) {
            nl.martijndwars.webpush.Subscription sub = new nl.martijndwars.webpush.Subscription(
                    subscription.getEndpoint(),
                    new nl.martijndwars.webpush.Subscription.Keys(
                            subscription.getP256dh(),
                            subscription.getAuth()
                    )
            );
            Notification notification = new Notification(
                    sub,
                    message
            );
            HttpResponse response = pushService.send(notification, Encoding.AES128GCM);
            log.info("Push message sent with status code: {}", response.getStatusLine().getStatusCode());
            log.info("Response: {}", response);
            String body = response.getEntity() != null ? EntityUtils.toString(response.getEntity()) : "";
            log.info("Push response status={}, body={}", response.getStatusLine(), body);
        }

    }
}
