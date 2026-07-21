package com.tienda.repository;

import com.tienda.domain.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends
        JpaRepository<Producto, Integer> {
    
    //Se define una consulta derivada -se profundiza en semana 8-
    public List<Producto> findByActivoTrue();

    //Consulta derivada que filtra productos de un rango de precios y lo ordena por precio
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(double precioInf, double precioSup);

    //Consulta JPQL que filtra productos de un rango de precios y lo ordena por precio
    @Query(value = "SELECT p FROM Producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaJPQL(double precioInf, double precioSup);

    //Consulta SQL que filtra productos de un rango de precios y lo ordena por precio
    @Query(nativeQuery = true,
            value = "SELECT * FROM producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaSQL(double precioInf, double precioSup);
    
    //Práctica #2: filtra productos con existencias menores o iguales al valor indicado
    //y los ordena de menor a mayor existencia
    public List<Producto> findByExistenciasLessThanEqualOrderByExistenciasAsc(int existencias);

}
