package co.com.pragma.application.dto.request;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class SmsRequestDto {

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String message;
}
