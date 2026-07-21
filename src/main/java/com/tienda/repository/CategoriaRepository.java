package com.tienda.repository;

import com.tienda.domain.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends
        JpaRepository<Categoria, Integer> {

    //Se define una consulta derivada -se profundiza en semana 8-
    public List<Categoria> findByActivoTrue();
}
