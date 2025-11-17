package co.com.pragma.infrastructure.input.rest;

import co.com.pragma.application.dto.request.SmsRequestDto;
import co.com.pragma.application.handler.ISmsHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/sms")
@RequiredArgsConstructor
public class SmsRestController {

    private final ISmsHandler smsHandler;


    @Operation(summary = "Enviar un mensaje de texto (SMS)",
            description = "Este endpoint recibe un número de destino y un cuerpo de mensaje, y utiliza el proveedor Twilio para realizar el envío.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud de envío aceptada y procesada exitosamente",
                    content = @Content
            ),
            @ApiResponse(responseCode = "400", description = "Petición inválida (ej. número de teléfono vacío o mal formato)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Map.class))
            ),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor o fallo en la comunicación con Twilio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Map.class))
            )
    })
    @PostMapping("/send")
    public ResponseEntity<Void> sendSms(@RequestBody SmsRequestDto smsRequestDto) {
        smsHandler.sendSms(smsRequestDto);
        return ResponseEntity.ok().build();
    }
}
