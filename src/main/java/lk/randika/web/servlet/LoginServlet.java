package lk.randika.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        if (username.equals("user") && password.equals("123")) {

            session.setAttribute("username", username);
            session.setAttribute("role", "USER");

            resp.sendRedirect("home.jsp");
        }else if (username.equals("admin") && password.equals("123")) {

            session.setAttribute("username", username);
            session.setAttribute("role", "ADMIN");

            resp.sendRedirect("admin/home.jsp");

        } else {
            req.setAttribute("message", "Invalid username or password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }

    }
}
