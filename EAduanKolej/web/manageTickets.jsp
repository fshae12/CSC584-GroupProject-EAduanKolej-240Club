<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'admin'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="tickets"/>
<c:set var="dupCount" value="${0}"/>
<c:forEach items="${tickets}" var="t">
    <c:if test="${duplicates[t.ticketId]}"><c:set var="dupCount" value="${dupCount + 1}"/></c:if>
</c:forEach>
<c:set var="shown" value="${0}"/>
<c:set var="unassignedCount" value="${0}"/>
<c:forEach items="${tickets}" var="t">
    <c:if test="${t.statusId eq 1 and empty t.technicianId}"><c:set var="unassignedCount" value="${unassignedCount + 1}"/></c:if>
</c:forEach>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>View Tickets - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app admin">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>View Tickets</b><small>Home / View Tickets</small></div></div>
                <div class="body">
                    <c:if test="${not empty successMessage}">
                        <div class="alert ok"><c:out value="${successMessage}"/></div>
                    </c:if>
                    <c:if test="${not empty errorMessage}">
                        <div class="alert bad"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <form class="toolbar" action="ManageTicketsServlet" method="get">
                        <input class="field" type="text" name="q" value="${fn:escapeXml(param.q)}" placeholder="Search ticket ID, title, student or technician">
                        <select class="field s" name="status">
                            <option value="">All status</option>
                            <option value="1" ${param.status eq '1' ? 'selected' : ''}>Pending</option>
                            <option value="2" ${param.status eq '2' ? 'selected' : ''}>In Progress</option>
                            <option value="3" ${param.status eq '3' ? 'selected' : ''}>Resolved</option>
                        </select>
                        <select class="field s" name="category">
                            <option value="">All category</option>
                            <c:forEach items="${categories}" var="cc">
                                <option value="${cc.categoryId}" ${param.category eq cc.categoryId ? 'selected' : ''}><c:out value="${cc.categoryName}"/></option>
                            </c:forEach>
                        </select>
                        <button class="btn" type="submit">Filter</button>
                    </form>
                    <c:if test="${dupCount gt 0}">
                        <div class="warnbar"><svg viewBox="0 0 24 24" fill="currentColor"><path d="M12 2L1 21h22L12 2zm-1 7h2v6h-2zm0 8h2v2h-2z"/></svg><div><b>${dupCount} possible duplicate report(s) found</b><span>Same room and category, not yet resolved. Review and delete the extra report.</span></div></div>
                    </c:if>
                    <c:if test="${unassignedCount gt 0}">
                        <div class="info gap"><b>${unassignedCount}</b> ticket(s) waiting to be assigned. Only active technicians from the ticket's department are listed, with their open tasks.</div>
                    </c:if>
                    <div class="card">
                        <div class="ch">All Tickets <span class="mut n">${fn:length(tickets)} tickets</span></div>
                        <c:if test="${not empty technicians}">
                            <div class="wlbar">
                                <span class="wlbar-t">Workload</span>
                                <c:forEach items="${technicians}" var="tm">
                                    <c:if test="${tm.value.isActive}">
                                        <c:set var="openTasks" value="${0}"/>
                                        <c:forEach items="${tickets}" var="ot">
                                            <c:if test="${ot.technicianId eq tm.key and ot.statusId ne 3}"><c:set var="openTasks" value="${openTasks + 1}"/></c:if>
                                        </c:forEach>
                                        <span class="wlc" title="${openTasks} open task(s)"><i>${fn:toUpperCase(fn:substring(tm.value.technicianName, 0, 1))}</i><c:out value="${tm.value.technicianName}"/><b class="${openTasks ge 3 ? 'hi' : ''}">${openTasks}</b></span>
                                    </c:if>
                                </c:forEach>
                            </div>
                        </c:if>
                        <div class="tbl">
                            <table>
                                <tr><th>Ticket</th><th>Student</th><th>Room</th><th>Category</th><th>Title</th><th>Status</th><th>Technician</th><th>Date Created</th><th>Date Solved</th><th>Action</th></tr>
                                <c:forEach items="${tickets}" var="t">
                                    <c:set var="stu" value="${students[t.studentId]}"/>
                                    <c:set var="tech" value="${technicians[t.technicianId]}"/>
                                    <c:if test="${(empty param.status or param.status eq t.statusId) and (empty param.category or param.category eq t.categoryId) and (empty param.q or fn:containsIgnoreCase(t.ticketId, param.q) or fn:containsIgnoreCase(t.title, param.q) or fn:containsIgnoreCase(stu.studentName, param.q) or fn:containsIgnoreCase(tech.technicianName, param.q))}">
                                        <c:set var="shown" value="${shown + 1}"/>
                                        <%@ include file="includes/ticketInfo.jspf" %>
                                        <tr class="${duplicates[t.ticketId] ? 'dup' : ''} ${t.statusId eq 1 and empty tech ? 'wait' : ''}">
                                            <td>#${t.ticketId}</td>
                                            <td><c:out value="${stu.studentName}"/></td>
                                            <td><c:out value="${rooms[stu.roomId].roomName}"/></td>
                                            <td><c:out value="${cat.categoryName}"/></td>
                                            <td><c:out value="${t.title}"/></td>
                                            <td><span class="pill ${stCls}">${stName}</span></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${not empty tech}"><span class="tech"><i>${fn:toUpperCase(fn:substring(tech.technicianName, 0, 1))}</i><c:out value="${tech.technicianName}"/></span></c:when>
                                                    <c:when test="${t.statusId eq 1}">
                                                        <form class="assign" action="AssignTicketServlet" method="post">
                                                            <input type="hidden" name="ticketId" value="${t.ticketId}">
                                                            <select class="field xs" name="technicianId" required>
                                                                <option value="">Select technician</option>
                                                                <c:forEach items="${technicians}" var="tm">
                                                                    <c:if test="${tm.value.departmentId eq cat.departmentId and tm.value.isActive}">
                                                                        <c:set var="openTasks" value="${0}"/>
                                                                        <c:forEach items="${tickets}" var="ot">
                                                                            <c:if test="${ot.technicianId eq tm.key and ot.statusId ne 3}"><c:set var="openTasks" value="${openTasks + 1}"/></c:if>
                                                                        </c:forEach>
                                                                        <option value="${tm.key}"><c:out value="${tm.value.technicianName}"/> &middot; ${openTasks} open</option>
                                                                    </c:if>
                                                                </c:forEach>
                                                            </select>
                                                            <button class="btn sm" type="submit">Assign</button>
                                                        </form>
                                                    </c:when>
                                                    <c:otherwise><span class="mut">Unassigned</span></c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td><fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${not empty t.dateSolve}"><fmt:formatDate value="${t.dateSolve}" pattern="dd MMM yyyy"/></c:when>
                                                    <c:otherwise><span class="mut">-</span></c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>
                                                <form class="inline" action="DeleteTicketServlet" method="post" onsubmit="return confirm('Delete ticket #${t.ticketId}?');">
                                                    <input type="hidden" name="ticketId" value="${t.ticketId}">
                                                    <button class="btn red" type="submit">Delete</button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:if>
                                </c:forEach>
                            </table>
                        </div>
                        <c:if test="${shown eq 0}">
                            <div class="empty">No tickets match your search.</div>
                        </c:if>
                    </div>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>
