package cl.rodrigo.qa.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import cl.rodrigo.qa.dao.ProductoDAO;
import cl.rodrigo.qa.modelo.Producto;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> lista = productoDAO.obtenerProductos();

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < lista.size(); i++) {
            Producto p = lista.get(i);
            String img = (p.getImagen() != null && !p.getImagen().isBlank())
                    ? p.getImagen()
                    : "https://picsum.photos/300/200?" + p.getIdProducto();

            json.append("{")
                .append("\"idProducto\":").append(p.getIdProducto()).append(",")
                .append("\"nombre\":\"").append(escaparJson(p.getNombre())).append("\",")
                .append("\"descripcion\":\"").append(escaparJson(p.getDescripcion())).append("\",")
                .append("\"precio\":").append(p.getPrecio()).append(",")
                .append("\"imagen\":\"").append(escaparJson(img)).append("\",")
                .append("\"stock\":").append(p.getStock())
                .append("}");

            if (i < lista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        try (PrintWriter out = response.getWriter()) {
            out.print(json.toString());
            out.flush();
        }
    }

    private String escaparJson(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "");
    }
}