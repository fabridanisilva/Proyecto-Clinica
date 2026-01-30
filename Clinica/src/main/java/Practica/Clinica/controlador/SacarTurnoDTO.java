package Practica.Clinica.controlador;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SacarTurnoDTO {

    Integer idPaciente;
    Integer idMedico;
    LocalDate fecha;
}
