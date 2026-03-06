<%-- 
    Document   : creatNewAccount
    Created on : Mar 2, 2026, 7:42:31 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!--tglb-->

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create</title>
    </head>
    <body>
        <h1>Create new account</h1>
        <form action="MainController" method="POST">
            <c:set var="errors" value="${requestScope.CREATE_ERRORS}"/>

            <!--            //BINH THUONG THI PHAI CHECK OBJ CHA NOT NULL + OBJECT BEN TRONG 
                            NOT NULL -> MOI DUNG DUOC, TRONG TAGLIB THI K CAN-->



            <!--chi luu nhung gia tri khong sensitive (tru password, confirm)-->
            Username* <input type="text" name="txtUserName" 
                             value="${param.txtUserName}" />(e.g from 6 to 20 character)<br/>
            <c:if test="${not empty errors.usernameLengthErr}">
                <p style="color: red">
                    ${errors.usernameLengthErr}
                </p>
            </c:if>

            <c:if test="${not empty errors.usernameIsExisted}">
                <p style="color: red">
                    ${errors.usernameIsExisted}
                </p>
            </c:if>


            Password* <input type="password" name="txtPassword" 
                             value="" />(e.g from 6 to 30 character)<br/>
            <c:if test="${not empty errors.passwordLengthErr}">
                <p style="color: red">
                    ${errors.passwordLengthErr}
                </p>
            </c:if>
                
                

            Confirm* <input type="password" name="txtConfirm" 
                            value="" /><br/>
            <c:if test="${not empty errors.confrimNotMatched}">
                <p style="color: red">
                    ${errors.confrimNotMatched}
                </p>
            </c:if>
                
                

            Full name* <input type="text" name="txtFullName" 
                              value="${param.txtFullName}" />(e.g from 2 to 50 character)<br/>
            <c:if test="${not empty errors.fullnameLengthErr}">
                <p style="color: red">
                    ${errors.fullnameLengthErr}
                </p>
            </c:if>


            <input type="submit" value="Create New Account" name="action" />
            <input type="reset" value="Reset" />
        </form>
    </body>
</html>
