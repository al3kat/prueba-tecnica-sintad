package pe.sintad.aletest.dto;
;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDto {
    private String mensaje;
    private List<String> detalles;
    private Integer codigo;
    private LocalDateTime fecha = LocalDateTime.now();
}
