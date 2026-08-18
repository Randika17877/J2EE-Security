package lk.randika.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.security.Principal;

@WebServlet("/logout")
public class Logout extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//

        Principal principal = req.getUserPrincipal();
        System.out.println(principal.getName());

        System.out.println(req.getRemoteUser());

        System.out.println(req.isUserInRole("USER"));

        req.getSession().invalidate();
        resp.sendRedirect(req.getContextPath() + "/user");

    }
}
