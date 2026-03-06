package pe.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationDAO;
import pe.model.registration.RegistrationDTO;

@WebServlet(name = "SearchLastnameServlet", urlPatterns = {"/SearchLastnameServlet"})
public class SearchLastnameServlet extends HttpServlet {

    // Tao bien hang 
    private final String SEARCH_PAGE = "search.html";
    private final String RESULT_PAGE = "search.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String url = SEARCH_PAGE;
        //1. Controller get all user information 
        String SearchValue = request.getParameter("txtSearchValue");
        try {
            if (SearchValue.trim().length() > 0) {
                //2. Controller call method of Model 
                //2.1 Controller initializes DAO object
                RegistrationDAO dao = new RegistrationDAO();
                //2.2 Controller call method of DAO object
                dao.searchLastname(SearchValue);
                //3. Controller procceses result
                List<RegistrationDTO> result = dao.getAccounts(); // => ket qua nam o DTO

//                if (result != null) { // have atleast record 
//                    log("STT\t Username \t Password \t Full name \t Role");
//                    int count = 0;
//                    for (RegistrationDTO dto : result) {
//                        log(""
//                                + ++count
//                                + "\t "
//                                + dto.getUsername()
//                                + " \t "
//                                + dto.getPassword()
//                                + " \t "
//                                + dto.getFullname()
//                                + " \t "
//                                + dto.isRole());
//                    }
//                } else { // no record
//                    log("No Record is matched!!");
//                }
                // Search bi thay doi do nguoi dung nen sai actribute
                request.setAttribute("SEARCH_RESULT", result); // => bay gio no da nam o Scope
                url = RESULT_PAGE;

            }////user type a valid keyword
        } catch (SQLException ex) {
            log("SearchLastnameServlet _ SQL " + ex.getMessage());
        } catch (ClassNotFoundException ex) {
            log("SearchLastnameServlet _ Class Not Found " + ex.getMessage());

        } finally {
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward(request, response);
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
