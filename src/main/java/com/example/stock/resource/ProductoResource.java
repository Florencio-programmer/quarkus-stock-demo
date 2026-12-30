package com.example.stock.resource;

import com.example.stock.dto.StockProductoResponse;
import com.example.stock.entity.Producto;
import com.example.stock.repository.ProductoRepository;
import com.example.stock.service.ProductoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/productos")
@Produces(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    ProductoRepository productoRepository;

    @Inject
    ProductoService productoService;


    @GET
    public List<Producto> listarProductos() {
        return productoRepository.listAll();
    }

    @GET
    @Path("/{sku}/stock")
    public StockProductoResponse consultarStockPorSku(@PathParam("sku") String sku) {
        // si el SKU no existe, responde 404
        Producto producto = productoRepository.buscarPorSku(sku)
                .orElseThrow(() -> new NotFoundException("No existe un producto con SKU " + sku));
        return new StockProductoResponse(
                producto.getSku(), producto.getNombre(), producto.getStock(), producto.getPrecio());
    }

    @GET
    @Path("/stock-bajo/{umbral}")
    public List<StockProductoResponse> listarStockBajo(@PathParam("umbral") Integer umbral) {
        return productoRepository.listarConStockMenorIgualA(umbral)
                .stream()
                .map(p -> new StockProductoResponse(
                        p.getSku(), p.getNombre(), p.getStock(), p.getPrecio()))
                .toList();
    }


    @GET
    @Path("/disponibles")
    public List<StockProductoResponse> listarDisponibles() {
        return productoService.listarDisponibles();
    }
    @GET
    @Path("/agotados")
    public List<StockProductoResponse> listarAgotados() {
        return productoService.listarAgotados();
    }


}
