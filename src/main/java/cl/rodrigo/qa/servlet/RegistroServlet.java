package cl.rodrigo.qa.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import cl.rodrigo.qa.dao.UsuarioDAO;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String usuario = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        if (usuario == null || usuario.trim().isEmpty() ||
            correo == null || correo.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            response.sendRedirect("registro.html?error=campos_vacios");
            return;
        }

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean registrado = usuarioDAO.registrarUsuario(
                usuario.trim(),
                correo.trim(),
                password.trim()
        );

        if (registrado) {
            response.sendRedirect("registro.html?status=ok");
        } else {
            response.sendRedirect("registro.html?error=duplicado");
        }
    }
}
