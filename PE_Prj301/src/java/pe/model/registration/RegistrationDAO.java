/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model.registration;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.utils.DbUtils;

/**
 *
 * @author ASUS
 */
public class RegistrationDAO implements Serializable {

    public boolean checkLogin(String username, String password)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "Select username "
                        + "From Registration "
                        + "Where username=? " //ở vị trí số 1
                        + "And password=? "; // ở vị trí số 2
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                stm.setString(2, password);
                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                if (rs.next()) {
                    result = true;
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
        return result;
    }
    private List<RegistrationDTO> accounts;

    public List<RegistrationDTO> getAccounts() {
        return accounts;
    }

    public void searchLastname(String searchValue) throws SQLException, ClassNotFoundException {

        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "SELECT username, password, lastname, isAdmin "
                        + "FROM Registration "
                        + "WHERE lastname LIKE ?";

                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, "%" + searchValue + "%");

                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                while (rs.next()) {
                    // 5.1 : Model get data from Result Set
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String fullname = rs.getString("lastname");
                    boolean role = rs.getBoolean("isAdmin");
                    //5.2 Model sẽ sets data vào DTO Object
                    RegistrationDTO dto = new RegistrationDTO(username, password, fullname, role);
                    if (this.accounts == null) {
                        this.accounts = new ArrayList<>();
                    }
                    this.accounts.add(dto);

                } // end traverse aech rows of table 
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }

    }

    public boolean deleteAccount(String username)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "Delete From Registration "
                        + "Where username=? "; //ở vị trí số 1
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                //4. Execute Query
                int effectedRows = stm.executeUpdate();
                //5. Xử lí kết quả <=> 16
                if (effectedRows > 0) {
                    result = true;
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
        return result;

    }

    public boolean updatePassRole(String userName, String password, String role)
            throws SQLException, ClassNotFoundException {
        Connection cnn = null;
        PreparedStatement ps = null;
        boolean result = false;

        if (role.equals("ON")) {
            role = "1";
        } else {
            role = "0";
        }

        try {
            //1. Connect to DB
            cnn = DbUtils.getConnection();

            if (cnn != null) {
                //2. Create SQL String
                String sql = "UPDATE Registration "
                        + "SET password = ?, "
                        + "isAdmin = ? "
                        + "WHERE username = ? ";

                //3. Create Prepeared Statement
                ps = cnn.prepareStatement(sql);
                ps.setString(1, password);
                ps.setString(2, role);
                ps.setString(3, userName);

                //4. Execute Statement
                int affectedRow = ps.executeUpdate();

                //5. Process result
                if (affectedRow > 0) {
                    result = true;
                }
            }
        } finally {
            if (ps != null) {
                ps.close();
            }
            if (cnn != null) {
                cnn.close();
            }

            return result;
        }
    }

    //KHI INSERT VAO DATABASE PHAI TRUYEN HET TAT CA FIELD, CAI NAO KHONG DIEN THI GAN DEFAULT
    //KHI TRUYEN > 1 THAM SO, NEU NO CO QUAN HE VOI NHAU, TRUYEN DUOI DANG OBJECT
    public boolean creatAccount(RegistrationDTO account) throws SQLException, ClassNotFoundException {
        boolean result = false; //chi co mot dau ra, vi no luon 100% di qua bien nay, tuyet doi khong co return true false
        Connection con = null;
        PreparedStatement stm = null;

        try {//copy xoa sqlstring, xoa cau lenh xu ly
            //1. Model connecs DB
            con = DbUtils.getConnection();

            if (con != null) {// connection is available
                //2. Create the SQL String
                String sql = "INSERT INTO Registration ("
                        + "username, password, lastname, isAdmin"
                        + ") VALUES ("
                        + "?, ?, ?, ?"
                        + ")";

                //3. Create Statement Object
                stm = con.prepareStatement(sql);
                stm.setString(1, account.getUsername());
                stm.setString(2, account.getPassword());
                stm.setString(3, account.getFullname());
                stm.setBoolean(4, account.isRole());

                //4. Execute Statement Object
                int rowAffected = stm.executeUpdate();

                //5. Process result
                if (rowAffected > 0) {
                    result = true;
                }
            }

        } finally {

            if (stm != null) {
                stm.close();
            }

            if (con != null) {
                con.close();
            }
        }
        return result;
    }

}
