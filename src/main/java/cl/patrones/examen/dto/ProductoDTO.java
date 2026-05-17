package cl.patrones.examen.productos.dto;

public class ProductoDTO {

    private final String sku;
    private final String nombre;
    private final String imagen;
    private final long precioLista;
    private final long precioFinal;

    public ProductoDTO(String sku,
                       String nombre,
                       String imagen,
                       long precioLista,
                       long precioFinal) {
        this.sku = sku;
        this.nombre = nombre;
        this.imagen = imagen;
        this.precioLista = precioLista;
        this.precioFinal = precioFinal;
    }

    public String getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public long getPrecioLista() {
        return precioLista;
    }

    public long getPrecioFinal() {
        return precioFinal;
    }
}