package Practica.Clinica.repositorio;

import Practica.Clinica.modelo.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepositorio extends JpaRepository<Medico,Integer> {
}
