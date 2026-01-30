package Practica.Clinica.servicio;

import Practica.Clinica.modelo.Medico;
import Practica.Clinica.repositorio.MedicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicoServicio {
    @Autowired
    MedicoRepositorio medicoRepositorio;



    public String agregarMedico(Medico medico) {
        medicoRepositorio.save(medico);
        return "Se agendo el medico";
    }
}
