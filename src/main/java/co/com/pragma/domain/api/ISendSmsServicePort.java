package co.com.pragma.domain.api;

import co.com.pragma.domain.model.SmsModel;

public interface ISendSmsServicePort {
    void sendSms(SmsModel smsModel);
}
