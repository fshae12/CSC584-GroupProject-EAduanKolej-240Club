<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Register - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body class="auth-page">
        <div class="auth">
            <div class="logo">EA</div>
            <h1>Create Account</h1>
            <p class="sub">Student registration for E-Aduan Kolej</p>
            <c:if test="${not empty errorMessage}">
                <div class="alert bad"><c:out value="${errorMessage}"/></div>
            </c:if>
            <form id="regForm" action="RegisterServlet" method="post">
                <label class="lbl" for="studentName">Full name <i>*</i></label>
                <input class="field" type="text" id="studentName" name="studentName" value="${fn:escapeXml(param.studentName)}" placeholder="Your full name" required>
                <label class="lbl" for="matrikNo">Matric no. <i>*</i></label>
                <input class="field" type="text" id="matrikNo" name="matrikNo" value="${fn:escapeXml(param.matrikNo)}" placeholder="2023123456" pattern="[0-9]{10}" title="10 digits" required>
                <label class="lbl" for="studentPhoneNo">Phone no. <i>*</i></label>
                <input class="field" type="tel" id="studentPhoneNo" name="studentPhoneNo" value="${fn:escapeXml(param.studentPhoneNo)}" placeholder="01X-XXXXXXX" pattern="01[0-9]-?[0-9]{7,8}" title="Format 01X-XXXXXXX" required>
                <label class="lbl" for="studentEmail">Email <i>*</i></label>
                <input class="field" type="email" id="studentEmail" name="studentEmail" value="${fn:escapeXml(param.studentEmail)}" placeholder="Enter your email" required>
                <label class="lbl" for="roomId">Room <i>*</i></label>
                <select class="field" id="roomId" name="roomId" required>
                    <option value="">-- Select your room --</option>
                    <c:forEach items="${rooms}" var="r">
                        <option value="${r.roomId}" ${param.roomId eq r.roomId ? 'selected' : ''}><c:out value="${r.roomName}"/> (<c:out value="${r.block}"/>)</option>
                    </c:forEach>
                </select>
                <label class="lbl" for="studentPassword">Password <i>*</i></label>
                <input class="field" type="password" id="studentPassword" name="studentPassword" placeholder="Min. 8 characters" minlength="8" required>
                <label class="lbl" for="confirmPassword">Confirm password <i>*</i></label>
                <input class="field" type="password" id="confirmPassword" name="confirmPassword" placeholder="Must match" minlength="8" required>
                <p class="err" id="regErr"></p>
                <button class="btn full" type="submit">Register</button>
            </form>
            <p class="small">Already have an account? <a href="login.jsp">Back to login</a></p>
        </div>
        <script>
            document.getElementById("regForm").addEventListener("submit", function (e) {
                if (document.getElementById("studentPassword").value !== document.getElementById("confirmPassword").value) {
                    e.preventDefault();
                    document.getElementById("regErr").textContent = "Passwords do not match.";
                }
            });
        </script>
    </body>
</html>
