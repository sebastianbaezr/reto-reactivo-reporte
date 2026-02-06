package co.com.bancolombia.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum DomainErrorCode {
    BOOTCAMP_ID_REQUIRED("BOOTCAMP_ID_REQUIRED", "El ID del bootcamp es obligatorio"),
    INVALID_BOOTCAMP_ID("INVALID_BOOTCAMP_ID", "El ID del bootcamp debe ser un número positivo"),
    AT_LEAST_ONE_FIELD_REQUIRED("AT_LEAST_ONE_FIELD_REQUIRED", "Debe proporcionar al menos un campo para actualizar");

    private final String code;
    private final String message;
}
