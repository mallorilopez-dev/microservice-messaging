package co.com.pragma.application.mapper;

import co.com.pragma.application.dto.request.SmsRequestDto;
import co.com.pragma.domain.model.SmsModel;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ISmsRequestMapper {
    SmsModel toModel(SmsRequestDto requestDto);
}
