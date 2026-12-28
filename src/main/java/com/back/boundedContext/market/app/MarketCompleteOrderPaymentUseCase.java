package com.back.boundedContext.market.app;


import com.back.boundedContext.cash.app.useCase.CashSupport;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;

    public void handle (CashOrderPaymentSucceededEvent event){
        Order order = orderRepository.findById(event.getOrder().getId()).get();

        order.completePayment();
    }


}
