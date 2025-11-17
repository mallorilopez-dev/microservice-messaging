package co.com.pragma.application.handler.impl;

import co.com.pragma.application.dto.request.SmsRequestDto;
import co.com.pragma.application.handler.ISmsHandler;
import co.com.pragma.application.mapper.ISmsRequestMapper;
import co.com.pragma.domain.api.ISendSmsServicePort;
import co.com.pragma.domain.model.SmsModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsHandler implements ISmsHandler {

    private final ISendSmsServicePort smsServicePort;
    private final ISmsRequestMapper smsRequestMapper;

    @Override
    public void sendSms(SmsRequestDto smsRequestDto) {
        SmsModel smsModel = smsRequestMapper.toModel(smsRequestDto);

        smsServicePort.sendSms(smsModel);
    }
}
