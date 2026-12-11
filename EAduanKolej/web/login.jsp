<%@page contentType="text/html" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Login - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body class="auth-page">
        <div class="auth">
            <div class="logo">EA</div>
            <h1>E-Aduan Kolej</h1>
            <p class="sub">Hostel maintenance &amp; repair</p>
            <c:if test="${not empty errorMessage}">
                <div class="alert bad"><c:out value="${errorMessage}"/></div>
            </c:if>
            <c:if test="${not empty successMessage}">
                <div class="alert ok"><c:out value="${successMessage}"/></div>
            </c:if>
            <form action="LoginServlet" method="post">
                <label class="lbl" for="email">Email <i>*</i></label>
                <input class="field" type="email" id="email" name="email" value="${fn:escapeXml(param.email)}" placeholder="Enter your email" required>
                <label class="lbl" for="password">Password <i>*</i></label>
                <input class="field" type="password" id="password" name="password" placeholder="Enter your password" required>
                <button class="btn full" type="submit">Login</button>
            </form>
            <p class="small">No account? <a href="RegisterServlet">Register here</a></p>
        </div>
    </body>
</html>
