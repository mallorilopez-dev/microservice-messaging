package co.com.pragma.domain.usecase;

import co.com.pragma.domain.api.ISendSmsServicePort;
import co.com.pragma.domain.model.SmsModel;
import co.com.pragma.domain.spi.ITwilioPort;

public class SendSmsUseCase implements ISendSmsServicePort {

    private final ITwilioPort twilioPort;

    public SendSmsUseCase(ITwilioPort twilioPort) {
        this.twilioPort = twilioPort;
    }

    @Override
    public void sendSms(SmsModel smsModel) {
        twilioPort.sendSms(smsModel.getPhoneNumber(), smsModel.getMessage());
    }
}
