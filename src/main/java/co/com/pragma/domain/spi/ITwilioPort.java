package co.com.pragma.domain.spi;

public interface ITwilioPort {
    void sendSms(String phoneNumber, String messageBody);
}
