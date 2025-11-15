package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import metier.IMetier;
import model.Client;

public class ServletController extends HttpServlet {

    private IMetier metier;

    @Override
    public void init() throws ServletException {
        try {
            ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
            metier = (IMetier) context.getBean("metier");
        } catch (Exception e) {
            throw new ServletException("Erreur lors du chargement du contexte Spring", e);
        }
    }




    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {
            request.setAttribute("clients", metier.listeClients());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } 
        else if (action.equals("ajouter")) {
            request.getRequestDispatcher("ajouter.jsp").forward(request, response);
        }
        else if (action.equals("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("client", metier.getClient(id));
            request.getRequestDispatcher("editer.jsp").forward(request, response);
        }
        else if (action.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            metier.supprimerClient(id);
            response.sendRedirect("ServletController?action=list");
        }
        else if (action.equals("search")) {
            String keyword = request.getParameter("keyword");
            request.setAttribute("clients", metier.rechercherClients(keyword));
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action.equals("save")) {
            Client c = new Client(
                    request.getParameter("nom"),
                    request.getParameter("prenom"),
                    Integer.parseInt(request.getParameter("age"))
            );
            metier.ajouterClient(c);
        }
        else if (action.equals("update")) {
            Client c = new Client(
                    Integer.parseInt(request.getParameter("id")),
                    request.getParameter("nom"),
                    request.getParameter("prenom"),
                    Integer.parseInt(request.getParameter("age"))
            );
            metier.modifierClient(c);
        }

        response.sendRedirect("ServletController?action=list");
    }
}
