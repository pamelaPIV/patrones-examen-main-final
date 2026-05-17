package cl.patrones.examen.pruebas;

import cl.patrones.examen.descuentos.DescuentoEmpleadoStrategy;
import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class DescuentoEmpleadoStrategyTest {

    @Test
    void debeAplicarDescuentoCincoPorCientoSiEsEmpleado() {
        Producto producto = mock(Producto.class);
        UserDetails usuario = mock(UserDetails.class);
        GrantedAuthority autoridad = mock(GrantedAuthority.class);

        when(autoridad.getAuthority()).thenReturn("ROLE_EMPLEADO");
        doReturn(List.of(autoridad)).when(usuario).getAuthorities();
        when(producto.getPrecioLista()).thenReturn(100_000L);

        DescuentoEmpleadoStrategy estrategia = new DescuentoEmpleadoStrategy();

        double descuento = estrategia.calcularDescuento(producto, usuario);

        assertEquals(5_000.0, descuento, 0.01);
    }
}