package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.domain.Producto;
import org.springframework.security.core.userdetails.UserDetails;

public interface DescuentoStrategy {
    double calcularDescuento(Producto producto, UserDetails usuario);
}