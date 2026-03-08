package com.foro.hub.domain.topico;

public record DatosActualizarTopico(
        String titulo,
        String mensaje,
        Long cursoId
) {}