package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.domain.Producto;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class DescuentoEmpleadoStrategy implements DescuentoStrategy {

    @Override
    public double calcularDescuento(Producto producto, UserDetails usuario) {
        boolean esEmpleado = usuario.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_EMPLEADO"));

        if (esEmpleado) {
            return producto.getPrecioLista() * 0.05;
        }
        return 0;
    }
}