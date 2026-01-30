package Practica.Clinica.servicio;

import Practica.Clinica.modelo.Paciente;
import Practica.Clinica.repositorio.PacienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PacienteServicio {
    @Autowired
    PacienteRepositorio pacienteRepositorio;
    public String agregarPaciente(Paciente paciente){
        pacienteRepositorio.save(paciente);
        return "se agendo el paciente";
    }
}
