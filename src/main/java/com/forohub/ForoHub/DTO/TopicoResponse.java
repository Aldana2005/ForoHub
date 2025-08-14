package com.forohub.ForoHub.DTO;

import java.time.LocalDateTime;
import com.forohub.ForoHub.model.Topico;

public record TopicoResponse(
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String estado,
        String autor,
        String curso
) {
    public TopicoResponse(Topico topico) {
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus().name(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );
    }
}