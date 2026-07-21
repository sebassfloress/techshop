package com.tienda.service;

import com.tienda.domain.Producto;
import com.tienda.repository.ProductoRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProductoService {

    // Se hace uso del repositorio ProductoRepository
    private final ProductoRepository productoRepository;

    // Se hace uso del servicio FirebaseStorageService
    private final FirebaseStorageService firebaseStorageService;

    public ProductoService(ProductoRepository productoRepository,
            FirebaseStorageService firebaseStorageService) {

        this.productoRepository = productoRepository;
        this.firebaseStorageService = firebaseStorageService;
    }

    // Recupera en un ArrayList todos los registros de producto o sólo activos
    @Transactional(readOnly = true)
    public List<Producto> getProductos(boolean activo) {
        if (activo) {
            return productoRepository.findByActivoTrue();
        }
        return productoRepository.findAll();
    }

    // Recupera un registro de producto si existe
    @Transactional(readOnly = true)
    public Optional<Producto> getProducto(Integer idProducto) {
        return productoRepository.findById(idProducto);
    }

    // Si Producto trae un idProducto... se actualiza el registro, sino se crea
    @Transactional
    public void save(Producto producto, MultipartFile imagenFile) {
        //se "salva" la producto
        productoRepository.save(producto);

        if (!imagenFile.isEmpty()) {  //Nos pasan una imagen... 
            try {
                String ruta = firebaseStorageService.uploadImage(
                        imagenFile,
                        "producto",
                        producto.getIdProducto());

                producto.setRutaImagen(ruta);
                productoRepository.save(producto);

            } catch (IOException e) {

            }
        }
    }

    //Si idProducto existe, se elimina... si no tiene productos asociados
    @Transactional
    public void delete(Integer idProducto) {
        //Se valida que la producto exista...
        if (!productoRepository.existsById(idProducto)) {
            //Se lanza una excepción para indicarle al usuario que no se eliminó
            throw new IllegalArgumentException("La producto con ID " + idProducto + " no existe!");
        }
        try {
            productoRepository.deleteById(idProducto);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la producto, tiene productos asociados");
        }
    }

    //Consulta derivada que filtra productos de un rango de precios y lo ordena por precio
    @Transactional(readOnly = true)
    public List<Producto> consultaDerivada(double precioInf, double precioSup) {
        return productoRepository.findByPrecioBetweenOrderByPrecioAsc(precioInf,
                precioSup);
    }

    //Consulta jpql que filtra productos de un rango de precios y lo ordena por precio
    @Transactional(readOnly = true)
    public List<Producto> consultaJPQL(double precioInf, double precioSup) {
        return productoRepository.consultaJPQL(precioInf, precioSup);
    }

    //Consulta sql que filtra productos de un rango de precios y lo ordena por precio
    @Transactional(readOnly = true)
    public List<Producto> consultaSQL(double precioInf, double precioSup) {
        return productoRepository.consultaSQL(precioInf, precioSup);
    }

    //Práctica #2
    //Consulta derivada que filtra productos por existencias y los ordena de menor a mayor
    @Transactional(readOnly = true)
    public List<Producto> consultaExistencias(int existencias) {
        return productoRepository.findByExistenciasLessThanEqualOrderByExistenciasAsc(existencias);
    }
}
