package cl.rodrigo.qa.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import cl.rodrigo.qa.dao.UsuarioDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String usuario =
                request.getParameter("usuario");

        String password =
                request.getParameter("password");
        
        
        System.out.println("Usuario recibido: " + usuario);
        System.out.println("Password recibido: " + password);
        

        UsuarioDAO usuarioDAO =
               new UsuarioDAO();
        
        boolean loginValido =
                usuarioDAO.validarLogin(
                        usuario,
                        password);

        System.out.println(
                "Login válido: " + loginValido);

        if (usuarioDAO.validarLogin(
                usuario,
                password)) {

            response.sendRedirect(
                    "productos.html");

        } else {

            response.sendRedirect(
                    "Login.html");
        }
    }
}
