package com.api.gestion_tareas.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonValue;

@JsonFormat(shape = JsonFormat.Shape.STRING)
public enum EstadoTareaEnum {

    POR_HACER,
    EN_PROGRESO,
    FINALIZADA;

    @JsonValue
    public String getValue() {
        return name();
    }

    @JsonCreator
    public static EstadoTareaEnum formValue(String value) {
        if (value != null && value.isEmpty()) {
            return null;
        }
        for (EstadoTareaEnum p : values()) {
            if (p.name().equals(value)) {
                return p;
            }
        }
        return null;
    }
}
