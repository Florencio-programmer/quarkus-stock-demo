package com.example.stock.service;


import com.example.stock.dto.StockProductoResponse;
import com.example.stock.entity.Producto;
import com.example.stock.exception.SinStockException;
import com.example.stock.repository.ProductoRepository;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;


@ApplicationScoped
public class ProductoService {

    @Inject
    ProductoRepository productoRepository;

    public List<StockProductoResponse> listarDisponibles() {
        List<Producto> productos = productoRepository.listarDisponibles();
        if (productos.isEmpty()) {
            Log.warn("No hay productos con stock");
            throw new SinStockException("No hay productos con stock");
        }
        return aRespuestas(productos);
    }
    public List<StockProductoResponse> listarAgotados() {
        List<Producto> productos = productoRepository.listarAgotados();
        Log.infof("Productos agotados: %d", productos.size());
        return aRespuestas(productos);
    }
    private List<StockProductoResponse> aRespuestas(List<Producto> productos) {
        return productos.stream()
                .map(p -> new StockProductoResponse(p.getSku(), p.getNombre(), p.getStock(), p.getPrecio()))
                .toList();
    }
}
