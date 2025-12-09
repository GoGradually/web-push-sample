package me.webpushsample.controller.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class PushSubscriptionRequest {
    private String endpoint;
    private Map<String, String> keys;

    @Override
    public String toString() {
        return "PushSubscriptionRequest{" +
                "endpoint='" + endpoint + '\'' +
                ", keys=" + keys +
                '}';
    }
}
