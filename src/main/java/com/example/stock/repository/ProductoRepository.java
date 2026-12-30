package com.example.stock.repository;

import com.example.stock.entity.Producto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductoRepository implements PanacheRepository<Producto> {

    public Optional<Producto> buscarPorSku(String sku) {
        // completar el código para buscar un producto por su SKU utilizando PanacheRepository
        return null;
    }

    public List<Producto> listarConStockMenorIgualA(Integer umbral) {
        return list("stock <= ?1", Sort.by("stock"), umbral);
    }

    public List<Producto> listarDisponibles() {
        return list("stock > ?1", 0);
    }
    public List<Producto> listarAgotados() {
        return list("stock", 0);
    }


}
