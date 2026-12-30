<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'admin'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="addtech"/>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Register New Technician - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app admin">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Register New Technician</b><small>Home / Technicians / Register New Technician</small></div></div>
                <div class="body">
                    <c:if test="${not empty errorMessage}">
                        <div class="alert bad"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <c:if test="${not empty successMessage}">
                        <div class="alert ok"><c:out value="${successMessage}"/></div>
                    </c:if>
                    <form id="techForm" action="AddTechnicianServlet" method="post">
                        <div class="sec-card">
                            <div class="sec-h">1.0 Technician Details</div>
                            <div class="sec-b">
                                <label class="lbl" for="technicianName">Full name <i>*</i></label>
                                <input class="field" type="text" id="technicianName" name="technicianName" maxlength="100" value="${fn:escapeXml(param.technicianName)}" placeholder="Technician full name" required>
                                <label class="lbl" for="technicianPhoneNo">Phone no. <i>*</i></label>
                                <input class="field" type="tel" id="technicianPhoneNo" name="technicianPhoneNo" maxlength="15" value="${fn:escapeXml(param.technicianPhoneNo)}" placeholder="01X-XXXXXXX" pattern="01[0-9]-?[0-9]{7,8}" title="Format 01X-XXXXXXX" required>
                                <label class="lbl" for="technicianEmail">Email <i>*</i></label>
                                <input class="field" type="email" id="technicianEmail" name="technicianEmail" maxlength="100" value="${fn:escapeXml(param.technicianEmail)}" placeholder="name@kolej.com" required>
                                <label class="lbl" for="departmentId">Department <i>*</i></label>
                                <select class="field" id="departmentId" name="departmentId" required>
                                    <option value="">-- Please select --</option>
                                    <c:forEach items="${departments}" var="d">
                                        <option value="${d.departmentId}" ${param.departmentId eq d.departmentId ? 'selected' : ''}><c:out value="${d.departmentName}"/></option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="sec-card">
                            <div class="sec-h">2.0 Login Details</div>
                            <div class="sec-b">
                                <label class="lbl" for="technicianPassword">Password <i>*</i></label>
                                <input class="field" type="password" id="technicianPassword" name="technicianPassword" placeholder="Min. 6 characters" minlength="6" required>
                                <label class="lbl" for="confirmPassword">Confirm password <i>*</i></label>
                                <input class="field" type="password" id="confirmPassword" name="confirmPassword" placeholder="Must match" minlength="6" required>
                                <p class="err" id="techErr"></p>
                                <div class="info">The technician will log in with this email and password, and will only see tickets from the selected department.</div>
                            </div>
                        </div>
                        <div class="btn-row"><a class="btn outline" href="ManageTechniciansServlet">Back</a><button class="btn" type="submit">Register Technician</button></div>
                    </form>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
        <script>
            document.getElementById("techForm").addEventListener("submit", function (e) {
                if (document.getElementById("technicianPassword").value !== document.getElementById("confirmPassword").value) {
                    e.preventDefault();
                    document.getElementById("techErr").textContent = "Passwords do not match.";
                }
            });
        </script>
    </body>
</html>
