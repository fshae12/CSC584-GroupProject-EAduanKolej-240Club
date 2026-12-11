<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'student'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="tickets"/>
<c:set var="cPending" value="${0}"/>
<c:set var="cProgress" value="${0}"/>
<c:set var="cResolved" value="${0}"/>
<c:set var="shown" value="${0}"/>
<c:forEach items="${tickets}" var="t">
    <c:if test="${t.statusId eq 1}"><c:set var="cPending" value="${cPending + 1}"/></c:if>
    <c:if test="${t.statusId eq 2}"><c:set var="cProgress" value="${cProgress + 1}"/></c:if>
    <c:if test="${t.statusId eq 3}"><c:set var="cResolved" value="${cResolved + 1}"/></c:if>
</c:forEach>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>My Tickets - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app student">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>My Tickets</b><small>Home / My Tickets</small></div><a class="btn" href="NewComplaintServlet">+ New Complaint</a></div>
                <div class="body">
                    <c:if test="${not empty successMessage}">
                        <div class="alert ok"><c:out value="${successMessage}"/></div>
                    </c:if>
                    <div class="tabs">
                        <a class="${empty param.status ? 'on' : ''}" href="MyTicketsServlet">All (${fn:length(tickets)})</a>
                        <a class="${param.status eq '1' ? 'on' : ''}" href="MyTicketsServlet?status=1">Pending (${cPending})</a>
                        <a class="${param.status eq '2' ? 'on' : ''}" href="MyTicketsServlet?status=2">In Progress (${cProgress})</a>
                        <a class="${param.status eq '3' ? 'on' : ''}" href="MyTicketsServlet?status=3">Resolved (${cResolved})</a>
                    </div>
                    <div class="card">
                        <div class="ch">My Complaints</div>
                        <div class="tbl">
                            <table>
                                <tr><th>Ticket</th><th>Title</th><th>Category</th><th>Priority</th><th>Status</th><th>Date Created</th><th>Date Solved</th></tr>
                                <c:forEach items="${tickets}" var="t">
                                    <c:if test="${empty param.status or param.status eq t.statusId}">
                                        <c:set var="shown" value="${shown + 1}"/>
                                        <%@ include file="includes/ticketInfo.jspf" %>
                                        <tr>
                                            <td>#${t.ticketId}</td>
                                            <td><c:out value="${t.title}"/><small><c:out value="${t.description}"/></small></td>
                                            <td><c:out value="${cat.categoryName}"/></td>
                                            <td><span class="pill ${prCls}"><c:out value="${cat.priorityLevel}"/></span></td>
                                            <td><span class="pill ${stCls}">${stName}</span></td>
                                            <td><fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></td>
                                            <td><c:choose><c:when test="${empty t.dateSolve}">-</c:when><c:otherwise><fmt:formatDate value="${t.dateSolve}" pattern="dd MMM yyyy"/></c:otherwise></c:choose></td>
                                        </tr>
                                    </c:if>
                                </c:forEach>
                            </table>
                        </div>
                        <c:if test="${shown eq 0}">
                            <div class="empty">No complaints to show.</div>
                        </c:if>
                    </div>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>

