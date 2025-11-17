package co.com.pragma.infrastructure.configuration;

import co.com.pragma.domain.api.ISendSmsServicePort;
import co.com.pragma.domain.spi.ITwilioPort;
import co.com.pragma.domain.usecase.SendSmsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final ITwilioPort twilioPort;

    @Bean
    public ISendSmsServicePort smsServicePort() {
        return new SendSmsUseCase(twilioPort);
    }
}