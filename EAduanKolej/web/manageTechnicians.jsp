<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'admin'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="technicians"/>
<c:set var="activeCount" value="${0}"/>
<c:forEach items="${technicians}" var="t">
    <c:if test="${t.isActive}"><c:set var="activeCount" value="${activeCount + 1}"/></c:if>
</c:forEach>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Technicians - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app admin">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Technicians</b><small>Home / Technicians</small></div><a class="btn" href="AddTechnicianServlet">+ Register New Technician</a></div>
                <div class="body">
                    <c:if test="${not empty successMessage}">
                        <div class="alert ok"><c:out value="${successMessage}"/></div>
                    </c:if>
                    <c:if test="${not empty errorMessage}">
                        <div class="alert bad"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <div class="card">
                        <div class="ch">All Technicians <span class="mut n">${activeCount} active of ${fn:length(technicians)}</span></div>
                        <c:choose>
                            <c:when test="${empty technicians}">
                                <div class="empty">No technician registered yet.</div>
                            </c:when>
                            <c:otherwise>
                                <div class="tbl">
                                    <table>
                                        <tr><th>ID</th><th>Name</th><th>Email</th><th>Phone No.</th><th>Department</th><th>Status</th><th>Action</th></tr>
                                        <c:forEach items="${technicians}" var="t">
                                            <c:set var="deptName" value=""/>
                                            <c:forEach items="${departments}" var="d">
                                                <c:if test="${d.departmentId eq t.departmentId}"><c:set var="deptName" value="${d.departmentName}"/></c:if>
                                            </c:forEach>
                                            <tr>
                                                <td>#${t.technicianId}</td>
                                                <td><c:out value="${t.technicianName}"/></td>
                                                <td><c:out value="${t.technicianEmail}"/></td>
                                                <td><c:out value="${t.technicianPhoneNo}"/></td>
                                                <td><c:out value="${deptName}"/></td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${t.isActive}"><span class="pill p-resolved">Active</span></c:when>
                                                        <c:otherwise><span class="pill p-low">Inactive</span></c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${t.isActive}">
                                                            <form class="inline" action="ManageTechniciansServlet" method="post" onsubmit="return confirm('Deactivate <c:out value="${t.technicianName}"/>? This technician will no longer be able to log in.');">
                                                                <input type="hidden" name="technicianId" value="${t.technicianId}">
                                                                <input type="hidden" name="isActive" value="false">
                                                                <button class="btn red" type="submit">Deactivate</button>
                                                            </form>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <form class="inline" action="ManageTechniciansServlet" method="post">
                                                                <input type="hidden" name="technicianId" value="${t.technicianId}">
                                                                <input type="hidden" name="isActive" value="true">
                                                                <button class="btn green" type="submit">Activate</button>
                                                            </form>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    <div class="info">Deactivated technicians cannot log in, but their ticket history is kept.</div>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>
