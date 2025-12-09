package me.webpushsample.service;

import me.webpushsample.domain.Subscription;
import me.webpushsample.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

@Service
public class WebPushService {
    private final SubscriptionRepository subscriptionRepository;

    public WebPushService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public void subscribe(Subscription subscription) {
        subscriptionRepository.save(subscription);
    }
}
