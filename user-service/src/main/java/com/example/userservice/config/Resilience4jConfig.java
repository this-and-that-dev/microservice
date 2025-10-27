package com.example.userservice.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class Resilience4jConfig {

    @Bean
    public Customizer<Resilience4JCircuitBreakerFactory> circuitBreakerFactory() {

        CircuitBreakerConfig circuitBreakerConfig = CircuitBreakerConfig.custom()
                .failureRateThreshold(4) //전체 요청 중 실패한 요청의 비율이 4%를 넘으면 차단기가 작동
                .waitDurationInOpenState(Duration.ofMillis(1000)) //회로 차단기가 열린 상태에서 대기하는 시간을 설정한다. 이 경우 1000밀리초(1초) 동안 차단기가 열리며, 이 시간 동안 요청이 거부된다.
                .slidingWindowType(CircuitBreakerConfig.SlidingWindowType.COUNT_BASED) //슬라이딩 윈도우의 유형을 설정합니다. COUNT_BASED 는 요청 수에 기반하여 윈도우를 관리합니다. 즉, 일정 수의 요청을 기준으로 실패율을 계산합니다.
                .slidingWindowSize(2) //슬라이딩 윈도우의 크기를 설정합니다. 여기서는 최근 2개의 요청을 기준으로 실패율을 계산합니다.
                //만약 최근 두개 요청중 한개가 실패하면 실패율은 50%라서 위의 임계치 4%를 넘으므로 회로차단기가 오픈된다.
                //TIME_BASE 로 설정되고 size 가 10 일때는 10초동안 의 실패율을 계산한다.
                .build();

        TimeLimiterConfig timeLimiterConfig = TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(4)) //타임 리미터의 시간 초과 기간을 설정. 이 경우, 요청이 4초 이내에 완료되지 않으면 타임 리미터가 동작하여 circuitbreaker 를 open 시킨다.
                .build();
//        CircuitBreakerConfig circuitBreakerConfig = CicuitBreakerConfig.

        return factory -> factory.configureDefault(id -> new Resilience4JConfigBuilder(id)
                .timeLimiterConfig(timeLimiterConfig)
                .circuitBreakerConfig(circuitBreakerConfig)
                .build());
    }

}
