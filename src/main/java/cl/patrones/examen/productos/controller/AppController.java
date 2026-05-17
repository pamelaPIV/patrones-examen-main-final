package cl.patrones.examen.productos.controller;

import cl.patrones.examen.descuentos.CalculadorDescuento;
import cl.patrones.examen.productos.domain.Producto;
import cl.patrones.examen.productos.dto.ProductoDTO;
import cl.patrones.examen.productos.service.ProductoService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AppController {

	private final ProductoService productoService;
	private final CalculadorDescuento calculadorDescuento;

	public AppController(ProductoService productoService,
	                     CalculadorDescuento calculadorDescuento) {
		this.productoService = productoService;
		this.calculadorDescuento = calculadorDescuento;
	}

	@GetMapping("/")
	public String inicio(Model model) {

		List<? extends Producto> productos = productoService.getProductos();

		Object principal = SecurityContextHolder
				.getContext()
				.getAuthentication()
				.getPrincipal();

		UserDetails usuario = null;

		if (principal instanceof UserDetails) {
			usuario = (UserDetails) principal;
		}

		final UserDetails usuarioFinal = usuario;

		List<ProductoDTO> productosDTO = productos.stream()
				.map(p -> {
					long precioOriginal = p.getPrecioLista();
					long precioFinal = precioOriginal;

					if (usuarioFinal != null) {
						precioFinal = Math.round(
								calculadorDescuento.calcularPrecioFinal(p, usuarioFinal)
						);
					}

					return new ProductoDTO(
							p.getSku(),
							p.getNombre(),
							p.getImagen(),
							precioOriginal,
							precioFinal
					);
				})
				.toList();

		model.addAttribute("productos", productosDTO);
		model.addAttribute("usuario", usuario);

		return "inicio";
	}
}