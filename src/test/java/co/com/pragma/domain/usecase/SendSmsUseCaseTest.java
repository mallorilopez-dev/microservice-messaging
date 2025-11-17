package co.com.pragma.domain.usecase;

import co.com.pragma.domain.model.SmsModel;
import co.com.pragma.domain.spi.ITwilioPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SmsUseCaseTest {

    @Mock
    private ITwilioPort twilioPort;

    private SendSmsUseCase sendSmsUseCase;

    @BeforeEach
    void setUp() {
        sendSmsUseCase = new SendSmsUseCase(twilioPort);
    }

    @Test
    void shouldSendSmsSuccessfully() {
        String phoneNumber = "+573001234567";
        String message = "Tu pedido está listo. PIN: 123456";

        SmsModel smsModel =new SmsModel();
        smsModel.setPhoneNumber(phoneNumber);
        smsModel.setMessage(message);

        sendSmsUseCase.sendSms(smsModel);

        verify(twilioPort, times(1)).sendSms(phoneNumber, message);
    }
}
