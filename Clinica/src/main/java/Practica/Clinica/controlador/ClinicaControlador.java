package Practica.Clinica.controlador;

import Practica.Clinica.modelo.Medico;
import Practica.Clinica.modelo.Paciente;
import Practica.Clinica.servicio.MedicoServicio;
import Practica.Clinica.servicio.PacienteServicio;
import Practica.Clinica.servicio.TurnoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clinica")
public class ClinicaControlador {
    @Autowired
    PacienteServicio pacienteServicio;

    @Autowired
    MedicoServicio medicoServicio;

    @Autowired
    TurnoServicio turnoServicio;

    @PostMapping("/paciente")
    public String paciente(@RequestBody Paciente paciente){
        return pacienteServicio.agregarPaciente(paciente);
    }

    @PostMapping("/medico")
    public String medico(@RequestBody Medico medico){

        return medicoServicio.agregarMedico(medico);
    }

    @PostMapping("/agendar")
    public String sacarTurno(@RequestBody SacarTurnoDTO sacarTurnoDTO){
        return turnoServicio.agendarTurno(sacarTurnoDTO.getIdPaciente(),sacarTurnoDTO.getIdMedico(),sacarTurnoDTO.getFecha());
    }

    @PutMapping("/finalizar/{idTurno}")
    public String finalizarTurno(
            @PathVariable Integer idTurno, // 1. Capturamos el ID de la URL
            @RequestBody FinalizarTurnoDTO finalizarTurnoDTO // 2. Capturamos el diagnóstico del JSON
    ) {
        // Usamos el ID de la variable y el diagnóstico del DTO
        return turnoServicio.finalizarTurno(idTurno, finalizarTurnoDTO.getDiagnostico());
    }

}
