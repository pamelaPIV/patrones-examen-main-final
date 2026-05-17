package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.domain.Categoria;
import cl.patrones.examen.productos.domain.Producto;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Component
public class DescuentoDiaCategoriaStrategy implements DescuentoStrategy {

    private final Clock clock;

    // Constructor que usa Spring normalmente
    public DescuentoDiaCategoriaStrategy() {
        this(Clock.systemDefaultZone());
    }

    // Constructor para pruebas
    public DescuentoDiaCategoriaStrategy(Clock clock) {
        this.clock = clock;
    }

    @Override
    public double calcularDescuento(Producto producto, UserDetails usuario) {

        DayOfWeek dia = LocalDate.now(clock).getDayOfWeek();

        Categoria categoria = producto.getCategoria();

        String nombreCategoria = categoria.getNombre();

        if (dia == DayOfWeek.MONDAY &&
                nombreCategoria.equalsIgnoreCase("Compresores")) {

            return producto.getPrecioLista() * 0.06;
        }

        if (dia == DayOfWeek.TUESDAY &&
                nombreCategoria.equalsIgnoreCase("Esmeriles")) {

            return producto.getPrecioLista() * 0.08;
        }

        if (dia == DayOfWeek.WEDNESDAY &&
                nombreCategoria.equalsIgnoreCase("Taladros")) {

            return producto.getPrecioLista() * 0.10;
        }

        return 0;
    }
}