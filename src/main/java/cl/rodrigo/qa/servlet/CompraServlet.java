package cl.rodrigo.qa.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import cl.rodrigo.qa.dao.CompraDAO;
import cl.rodrigo.qa.modelo.Producto;

@WebServlet("/CompraServlet")
public class CompraServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String idsParam = request.getParameter("ids");

        if (idsParam == null || idsParam.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            escribirJson(response, false, "El carrito está vacío");
            return;
        }

        // Obtener idUsuario de la sesión (usa 1 por defecto si se entra directo a productos.html)
        HttpSession session = request.getSession(false);
        int idUsuario = 1;
        if (session != null && session.getAttribute("idUsuario") != null) {
            idUsuario = (int) session.getAttribute("idUsuario");
        }

        List<Producto> productos = new ArrayList<>();
        try {
            String[] idArray = idsParam.split(",");
            for (String idStr : idArray) {
                Producto p = new Producto();
                p.setIdProducto(Integer.parseInt(idStr.trim()));
                productos.add(p);
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            escribirJson(response, false, "Formato de productos inválido");
            return;
        }

        CompraDAO compraDAO = new CompraDAO();
        boolean exito = compraDAO.realizarCompra(idUsuario, productos);

        if (exito) {
            escribirJson(response, true, "Compra realizada correctamente");
        } else {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            escribirJson(response, false, "No se pudo completar la compra (stock insuficiente o error en BD)");
        }
    }

    private void escribirJson(HttpServletResponse response, boolean ok, String mensaje) throws IOException {
        try (PrintWriter out = response.getWriter()) {
            out.print("{\"ok\":" + ok + ",\"mensaje\":\"" + mensaje + "\"}");
            out.flush();
        }
    }
}
