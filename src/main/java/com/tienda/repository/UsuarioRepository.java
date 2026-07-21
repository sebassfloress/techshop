package com.tienda.repository;

import com.tienda.domain.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    //Se define una consulta derivada para buscar usuarios
    public Optional<Usuario> findByUsernameAndActivoTrue(String username);
}
