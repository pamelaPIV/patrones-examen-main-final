package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.domain.Producto;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculadorDescuento {

    private final List<DescuentoStrategy> estrategias;

    public CalculadorDescuento(List<DescuentoStrategy> estrategias) {
        this.estrategias = estrategias;
    }

    public double calcularPrecioFinal(Producto producto, UserDetails usuario) {
        double mayorDescuento = 0;

        for (DescuentoStrategy estrategia : estrategias) {
            double descuento = estrategia.calcularDescuento(producto, usuario);
            if (descuento > mayorDescuento) {
                mayorDescuento = descuento;
            }
        }

        return producto.getPrecioLista() - mayorDescuento;
    }
}