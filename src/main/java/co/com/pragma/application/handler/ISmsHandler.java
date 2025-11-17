package co.com.pragma.application.handler;

import co.com.pragma.application.dto.request.SmsRequestDto;

public interface ISmsHandler {
    void sendSms(SmsRequestDto smsRequestDto);
}
