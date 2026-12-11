<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'technician'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="update"/>
<c:set var="t" value="${ticket}"/>
<%@ include file="includes/ticketInfo.jspf" %>
<c:if test="${not empty category}"><c:set var="cat" value="${category}"/></c:if>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Update Ticket - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app tech">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Update Ticket #${t.ticketId}</b><small>Home / Assigned Tickets / #${t.ticketId}</small></div></div>
                <div class="body">
                    <c:if test="${not empty errorMessage}">
                        <div class="alert bad"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <c:choose>
                        <c:when test="${empty t}">
                            <div class="card"><div class="empty">Ticket not found. <a href="TechnicianDashboardServlet">Back to Assigned Tickets</a></div></div>
                        </c:when>
                        <c:otherwise>
                            <form action="UpdateStatusServlet" method="post">
                                <input type="hidden" name="ticketId" value="${t.ticketId}">
                                <div class="sec-card">
                                    <div class="sec-h">1.0 Ticket Details</div>
                                    <div class="sec-b kv">
                                        <div><span>Ticket ID</span>#${t.ticketId}</div>
                                        <div><span>Category</span><c:out value="${cat.categoryName}"/></div>
                                        <div><span>Priority</span><span class="pill ${prCls}"><c:out value="${cat.priorityLevel}"/></span></div>
                                        <div><span>Title</span><c:out value="${t.title}"/></div>
                                        <div><span>Date created</span><fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></div>
                                        <div><span>Current status</span><span class="pill ${stCls}">${stName}</span></div>
                                        <div class="full"><span>Description</span><c:out value="${t.description}"/></div>
                                    </div>
                                </div>
                                <div class="sec-card">
                                    <div class="sec-h">2.0 Reporter &amp; Location</div>
                                    <div class="sec-b kv">
                                        <div><span>Student name</span><c:out value="${student.studentName}"/></div>
                                        <div><span>Phone no.</span><c:out value="${student.studentPhoneNo}"/></div>
                                        <div><span>Room</span><c:out value="${room.roomName}"/><c:if test="${not empty room.block}">, <c:out value="${room.block}"/></c:if></div>
                                    </div>
                                </div>
                                <div class="sec-card">
                                    <div class="sec-h">3.0 Update Status</div>
                                    <div class="sec-b">
                                        <label class="lbl" for="statusId">New status <i>*</i></label>
                                        <select class="field" id="statusId" name="statusId" required>
                                            <option value="">-- Select status --</option>
                                            <option value="2" ${t.statusId eq 2 ? 'selected' : ''}>In Progress</option>
                                            <option value="3" ${t.statusId eq 3 ? 'selected' : ''}>Resolved</option>
                                        </select>
                                        <div class="info">When the status is set to Resolved, today's date is saved as Date Solved.</div>
                                    </div>
                                </div>
                                <div class="btn-row"><a class="btn outline" href="TechnicianDashboardServlet">Back</a><button class="btn" type="submit">Save Update</button></div>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>

