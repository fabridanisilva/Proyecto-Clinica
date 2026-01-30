package Practica.Clinica.repositorio;

import Practica.Clinica.modelo.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepositorio extends JpaRepository<Paciente,Integer> {
}
