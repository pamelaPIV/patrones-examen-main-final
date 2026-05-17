package cl.patrones.examen.pruebas;
import cl.patrones.examen.descuentos.CalculadorDescuento;
import cl.patrones.examen.descuentos.DescuentoStrategy;

import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CalculadorDescuentoTest {

    @Test
    void debeAplicarSoloElMayorDescuentoYNoSumarlos() {
        Producto producto = mock(Producto.class);
        UserDetails usuario = mock(UserDetails.class);

        DescuentoStrategy estrategia1 = mock(DescuentoStrategy.class);
        DescuentoStrategy estrategia2 = mock(DescuentoStrategy.class);

        when(producto.getPrecioLista()).thenReturn(100_000L);
        when(estrategia1.calcularDescuento(producto, usuario)).thenReturn(6_000.0);
        when(estrategia2.calcularDescuento(producto, usuario)).thenReturn(8_000.0);

        CalculadorDescuento calculador = new CalculadorDescuento(List.of(estrategia1, estrategia2));

        double precioFinal = calculador.calcularPrecioFinal(producto, usuario);

        assertEquals(92_000.0, precioFinal, 0.01);
        verify(estrategia1).calcularDescuento(producto, usuario);
        verify(estrategia2).calcularDescuento(producto, usuario);
    }

    @Test
    void siNoHayDescuentosDebeMantenerElPrecioOriginal() {
        Producto producto = mock(Producto.class);
        UserDetails usuario = mock(UserDetails.class);

        DescuentoStrategy estrategia1 = mock(DescuentoStrategy.class);
        DescuentoStrategy estrategia2 = mock(DescuentoStrategy.class);

        when(producto.getPrecioLista()).thenReturn(100_000L);
        when(estrategia1.calcularDescuento(producto, usuario)).thenReturn(0.0);
        when(estrategia2.calcularDescuento(producto, usuario)).thenReturn(0.0);

        CalculadorDescuento calculador = new CalculadorDescuento(List.of(estrategia1, estrategia2));

        double precioFinal = calculador.calcularPrecioFinal(producto, usuario);

        assertEquals(100_000.0, precioFinal, 0.01);
    }

    @Test
    void limitePrecioCeroDebeDarCero() {
        Producto producto = mock(Producto.class);
        UserDetails usuario = mock(UserDetails.class);

        DescuentoStrategy estrategia = mock(DescuentoStrategy.class);

        when(producto.getPrecioLista()).thenReturn(0L);
        when(estrategia.calcularDescuento(producto, usuario)).thenReturn(0.0);

        CalculadorDescuento calculador = new CalculadorDescuento(List.of(estrategia));

        double precioFinal = calculador.calcularPrecioFinal(producto, usuario);

        assertEquals(0.0, precioFinal, 0.01);
    }
}