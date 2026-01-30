package Practica.Clinica.servicio;

import Practica.Clinica.modelo.Medico;
import Practica.Clinica.modelo.Paciente;
import Practica.Clinica.modelo.Turno;
import Practica.Clinica.repositorio.MedicoRepositorio;
import Practica.Clinica.repositorio.PacienteRepositorio;
import Practica.Clinica.repositorio.TurnoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TurnoServicio {
    @Autowired
    TurnoRepositorio turnoRepositorio;
    @Autowired
    PacienteRepositorio pacienteRepositorio;
    @Autowired
    MedicoRepositorio medicoRepositorio;

    public String agendarTurno(Integer idPaciente, Integer idMedico, LocalDate fecha){
        Medico medico = medicoRepositorio.findById(idMedico).orElse(null);
        Paciente paciente = pacienteRepositorio.findById(idPaciente).orElse(null);
        Turno turno = new Turno();

        if (medico!=null && paciente!=null){
            turno.setCreacionTurno(LocalDate.now());
            turno.setMedico(medico);
            turno.setPaciente(paciente);
            turno.setFechaTurno(fecha);
            turno.setPendiente(true);
            turno.setDiagnostico(null);

            turnoRepositorio.save(turno);
        }else {
            return "el medico o paciente no existe";
        }


        return "se agendo el turno";
    }

    public String finalizarTurno(Integer idTurno,String diagnostico){

        Turno turno = turnoRepositorio.findById(idTurno).orElse(null);
        if (turno!=null){
            turno.setDiagnostico(diagnostico);
            turno.setPendiente(false);
            turnoRepositorio.save(turno);
        }else {
            return "no se encontro el turno";
        }

        return  "turno finalizado" ;
    }
}
