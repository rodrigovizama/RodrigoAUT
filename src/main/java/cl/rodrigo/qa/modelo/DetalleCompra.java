package cl.rodrigo.qa.modelo;

public class DetalleCompra {

    private int idProducto;
    private int cantidad;

    public DetalleCompra(int idProducto, int cantidad) {
        this.idProducto = idProducto;
        this.cantidad = cantidad;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
