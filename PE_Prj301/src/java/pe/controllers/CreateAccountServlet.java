package pe.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationCreateError;
import pe.model.registration.RegistrationDAO;
import pe.model.registration.RegistrationDTO;

/**
 *
 * @author ADMIN
 */
@WebServlet(name = "CreateAccountServlet", urlPatterns = {"/CreateAccountServlet"})
public class CreateAccountServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private final String ERROR_PAGE = "creatNewAccount.jsp";
    private final String LOGIN_PAGE = "login.html"; 

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String url = ERROR_PAGE;

            //1. Controller gets all data from user (user information)
            String username = request.getParameter("txtUserName");
            String password = request.getParameter("txtPassword");
            String confirm = request.getParameter("txtConfirm");
            String fullname = request.getParameter("txtFullName");

            RegistrationCreateError errors = new RegistrationCreateError();
            //Tao noi chua loi
            boolean foundErr = false;
            //Tao bien dieu khien loi

            //Co bao nhieu loi phai show het da nha =)) <=> Dung if (khong duoc dung else if)
            try {
                //2. Controller processes all users' errors
                if (username.trim().length() < 6
                        || username.trim().length() > 20) {
                    foundErr = true;
                    errors.setUsernameLengthErr("Username is required typing from 6 to 20 characters");
                }
                if (password.trim().length() < 6
                        || password.trim().length() > 30) {
                    foundErr = true;
                    errors.setPasswordLengthErr("Password is required typing from 6 to 30 characters");
                } //PASSWORD PHAI DUNG MOI CHECK CONFIRM
                else {
                    // Nho phai co NOT "!"
                    if (!confirm.trim().equals(password)) {
                        foundErr = true;
                        errors.setConfrimNotMatched("Confirm must match password");
                    }
                }

                if (fullname.trim().length() < 6
                        || fullname.trim().length() > 50) {
                    foundErr = true;
                    errors.setFullnameLengthErr("Full name is required typing from 2 to 50 characters");
                }

                if (foundErr) {
                    /*user errors --> show -->cache/ save errors into attribute of request
                    (dung Request scope vi Application scope thi no nho loi a troi =))
                    request scope thi no quen di luon
                    --> Transfer to errors page*/
                    request.setAttribute("CREATE_ERRORS", errors);
                } else {//no error
                    //3. Controller calls methods of model
                    //3.1 Controller initializes DAO object
                    RegistrationDAO dao = new RegistrationDAO();

                    //3.2 Controller calls dao methods
                    RegistrationDTO dto = new RegistrationDTO(username, password, fullname, false);
                    boolean result = dao.creatAccount(dto);
                    //4. Controller processes result
                    if (result) {
                        url = LOGIN_PAGE;
                    }//insert is success

                }

            } catch (SQLException ex) {//vi loi khi add primary key trung, loi cau lenh sql,...
                String errorMessage = ex.getMessage();
                log("CreateAccountServlet_SQLException " + errorMessage);
                //PHAI PHAN TICH MESSAGE VI NO CO RAT NHIEU LOI

                if (errorMessage.contains("duplicate")) {
                    errors.setUsernameIsExisted("Username:" + username + "is existed.");
                    request.setAttribute("CREATE_ERRORS", errors); //DONG BO SCOPE VI MINH VUA MODIFY
                    //VI O TREN MOI SET VO JAVEBEANS CHUA LOI THOI
                    // Dong code o tren Rat quan trong
                }
            } catch (ClassNotFoundException ex) {
                log("CreateAccountServlet_ClassNotFoundException " + ex.getMessage());
            } finally {
                //phai dung RequestDispatcher vi sendRedirect no tao request moi
                // cho nay no vua show loi cho nguoi dung sua
                RequestDispatcher rd = request.getRequestDispatcher(url);
                rd.forward(request, response);
            }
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
