package com.back.boundedContext.market.in;

import com.back.shared.post.out.PostApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
@RequiredArgsConstructor
public class MarketDataInit {

    private final PostApiClient postApiClient;

    @Bean
    @Order(3)
    public ApplicationRunner marketDataInitApplicationRunner(){
        return args -> {
            postApiClient.getItems()
                    .forEach(post -> System.out.println("post.getId() : " + post.getId()));
        };
    }

}
