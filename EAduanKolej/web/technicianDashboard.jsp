<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'technician'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="assigned"/>
<c:set var="cPending" value="${0}"/>
<c:set var="cProgress" value="${0}"/>
<c:set var="cResolved" value="${0}"/>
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
        <title>Assigned Tickets - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app tech">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Assigned Tickets</b><small>Home / Assigned Tickets</small></div></div>
                <div class="body">
                    <c:if test="${not empty successMessage}">
                        <div class="alert ok"><c:out value="${successMessage}"/></div>
                    </c:if>
                    <div class="kpis three">
                        <div class="k hl"><div class="i i-amber"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg></div><div><b style="color:#ea6a0a">${cPending}</b><span>Pending</span><small>new tickets to start</small></div></div>
                        <div class="k"><div class="i i-sky"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M14.7 6.3a4 4 0 0 0-5.4 5.4L4 17l3 3 5.3-5.3a4 4 0 0 0 5.4-5.4l-2.5 2.5-2.1-.4-.4-2.1z"/></svg></div><div><b style="color:#1d4ed8">${cProgress}</b><span>In Progress</span><small>currently repairing</small></div></div>
                        <div class="k"><div class="i i-green"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M8 12l3 3 5-6"/></svg></div><div><b style="color:#15803d">${cResolved}</b><span>Resolved</span><small>repairs completed</small></div></div>
                    </div>
                    <div class="card">
                        <div class="ch">My Task List <span class="mut n">Department tickets</span></div>
                        <c:choose>
                            <c:when test="${empty tickets}">
                                <div class="empty">No tickets for your department yet.</div>
                            </c:when>
                            <c:otherwise>
                                <div class="tbl">
                                    <table>
                                        <tr><th>Ticket</th><th>Room</th><th>Title</th><th>Category</th><th>Priority</th><th>Status</th><th>Date Created</th><th>Action</th></tr>
                                        <c:forEach items="${tickets}" var="t">
                                            <%@ include file="includes/ticketInfo.jspf" %>
                                            <c:set var="stu" value="${students[t.studentId]}"/>
                                            <tr>
                                                <td>#${t.ticketId}</td>
                                                <td><c:out value="${rooms[stu.roomId].roomName}"/></td>
                                                <td><c:out value="${t.title}"/></td>
                                                <td><c:out value="${cat.categoryName}"/></td>
                                                <td><span class="pill ${prCls}"><c:out value="${cat.priorityLevel}"/></span></td>
                                                <td><span class="pill ${stCls}">${stName}</span></td>
                                                <td><fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></td>
                                                <td><c:choose><c:when test="${t.statusId eq 3}"><span class="mut">Done</span></c:when><c:otherwise><a class="ob" href="UpdateStatusServlet?ticketId=${t.ticketId}">Update</a></c:otherwise></c:choose></td>
                                            </tr>
                                        </c:forEach>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>

