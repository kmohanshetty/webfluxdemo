package com.reactive.webfluxdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RestController
public class CurrencyConversionWebFluxController {

    private final WebClient webClient;

    public CurrencyConversionWebFluxController(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    @GetMapping("/currency-conversion-webflux/from/{from}/to/{to}/quantity/{quantity}")
    public Mono<CurrencyConversion> calculate(
            @PathVariable String from,
            @PathVariable String to,
            @PathVariable BigDecimal quantity) {

        return webClient.get()
                .uri("http://currency-exchange/currency-exchange/from/{from}/to/{to}",
                        from, to)
                .retrieve()
                .bodyToMono(CurrencyConversion.class)
                .map(exchange ->
                        new CurrencyConversion(
                                exchange.getId(),
                                from,
                                to,
                                quantity,
                                exchange.getConversionMultiple(),
                                quantity.multiply(exchange.getConversionMultiple()),
                                exchange.getEnvironment()
                        )
                );
    }
}
