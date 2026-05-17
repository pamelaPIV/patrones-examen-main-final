package cl.patrones.examen.pruebas;

import cl.patrones.examen.descuentos.DescuentoDiaCategoriaStrategy;

import cl.patrones.examen.productos.domain.Categoria;
import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class DescuentoDiaCategoriaStrategyTest {

    private Clock clockPara(LocalDate fecha) {
        ZoneId zone = ZoneId.systemDefault();
        return Clock.fixed(fecha.atStartOfDay(zone).toInstant(), zone);
    }

    @Test
    void lunesConCompresorDebeAplicarSeisPorCiento() {
        Producto producto = mock(Producto.class);
        Categoria categoria = mock(Categoria.class);
        UserDetails usuario = mock(UserDetails.class);

        when(producto.getCategoria()).thenReturn(categoria);
        when(categoria.getNombre()).thenReturn("Compresores");
        when(producto.getPrecioLista()).thenReturn(100_000L);

        DescuentoDiaCategoriaStrategy estrategia = new DescuentoDiaCategoriaStrategy(clockPara(LocalDate.of(2026, 5, 18))); // lunes

        double descuento = estrategia.calcularDescuento(producto, usuario);

        assertEquals(6_000.0, descuento, 0.01);
    }

    @Test
    void martesConEsmerilDebeAplicarOchoPorCiento() {
        Producto producto = mock(Producto.class);
        Categoria categoria = mock(Categoria.class);
        UserDetails usuario = mock(UserDetails.class);

        when(producto.getCategoria()).thenReturn(categoria);
        when(categoria.getNombre()).thenReturn("Esmeriles");
        when(producto.getPrecioLista()).thenReturn(100_000L);

        DescuentoDiaCategoriaStrategy estrategia = new DescuentoDiaCategoriaStrategy(clockPara(LocalDate.of(2026, 5, 19))); // martes

        double descuento = estrategia.calcularDescuento(producto, usuario);

        assertEquals(8_000.0, descuento, 0.01);
    }

    @Test
    void miercolesConTaladroDebeAplicarDiezPorCiento() {
        Producto producto = mock(Producto.class);
        Categoria categoria = mock(Categoria.class);
        UserDetails usuario = mock(UserDetails.class);

        when(producto.getCategoria()).thenReturn(categoria);
        when(categoria.getNombre()).thenReturn("Taladros");
        when(producto.getPrecioLista()).thenReturn(100_000L);

        DescuentoDiaCategoriaStrategy estrategia = new DescuentoDiaCategoriaStrategy(clockPara(LocalDate.of(2026, 5, 20))); // miércoles

        double descuento = estrategia.calcularDescuento(producto, usuario);

        assertEquals(10_000.0, descuento, 0.01);
    }

    @Test
    void siNoCoincideDiaNiCategoriaDebeRetornarCero() {
        Producto producto = mock(Producto.class);
        Categoria categoria = mock(Categoria.class);
        UserDetails usuario = mock(UserDetails.class);

        when(producto.getCategoria()).thenReturn(categoria);
        when(categoria.getNombre()).thenReturn("Taladros");
        when(producto.getPrecioLista()).thenReturn(100_000L);

        DescuentoDiaCategoriaStrategy estrategia = new DescuentoDiaCategoriaStrategy(clockPara(LocalDate.of(2026, 5, 18))); // lunes

        double descuento = estrategia.calcularDescuento(producto, usuario);

        assertEquals(0.0, descuento, 0.01);
    }
}