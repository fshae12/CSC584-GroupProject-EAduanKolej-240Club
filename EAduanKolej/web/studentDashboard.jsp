<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'student'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="dashboard"/>
<c:set var="cPending" value="${0}"/>
<c:set var="cProgress" value="${0}"/>
<c:set var="cResolved" value="${0}"/>
<c:set var="latest" value="${null}"/>
<c:forEach items="${tickets}" var="t">
    <c:if test="${t.statusId eq 1}"><c:set var="cPending" value="${cPending + 1}"/></c:if>
    <c:if test="${t.statusId eq 2}">
        <c:set var="cProgress" value="${cProgress + 1}"/>
        <c:if test="${empty latest}"><c:set var="latest" value="${t}"/></c:if>
    </c:if>
    <c:if test="${t.statusId eq 3}"><c:set var="cResolved" value="${cResolved + 1}"/></c:if>
</c:forEach>
<c:if test="${empty latest and not empty tickets}"><c:set var="latest" value="${tickets[0]}"/></c:if>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Dashboard - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app student">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Dashboard</b><small>Home / Dashboard</small></div><a class="btn" href="NewComplaintServlet">+ New Complaint</a></div>
                <div class="body">
                    <c:if test="${cPending gt 0}">
                        <div class="banner"><svg viewBox="0 0 24 24" fill="currentColor"><path d="M12 2a6 6 0 0 0-6 6v4l-2 3h16l-2-3V8a6 6 0 0 0-6-6zm-2 16a2 2 0 0 0 4 0z"/></svg><div><b>${cPending} complaint(s) still waiting for a technician</b><span>The status will change once the repair starts.</span></div><a class="bb" href="MyTicketsServlet?status=1">View Status &rarr;</a></div>
                    </c:if>
                    <div class="kpis">
                        <a class="k" href="MyTicketsServlet"><div class="i i-blue"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="5" y="3" width="14" height="18" rx="2"/><path d="M9 8h6M9 12h6M9 16h4"/></svg></div><div><b>${fn:length(tickets)}</b><span>Total Complaints</span><small>since registration</small></div></a>
                        <a class="k hl" href="MyTicketsServlet?status=1"><div class="i i-amber"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg></div><div><b style="color:#ea6a0a">${cPending}</b><span>Pending</span><small>waiting for technician</small></div></a>
                        <a class="k" href="MyTicketsServlet?status=2"><div class="i i-sky"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M14.7 6.3a4 4 0 0 0-5.4 5.4L4 17l3 3 5.3-5.3a4 4 0 0 0 5.4-5.4l-2.5 2.5-2.1-.4-.4-2.1z"/></svg></div><div><b style="color:#1d4ed8">${cProgress}</b><span>In Progress</span><small>being repaired</small></div></a>
                        <a class="k" href="MyTicketsServlet?status=3"><div class="i i-green"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M8 12l3 3 5-6"/></svg></div><div><b style="color:#15803d">${cResolved}</b><span>Resolved</span><small>repairs completed</small></div></a>
                    </div>
                    <div class="cols">
                        <div class="card">
                            <div class="ch">My Complaints <a class="ob" href="MyTicketsServlet">View All</a></div>
                            <c:choose>
                                <c:when test="${empty tickets}">
                                    <div class="empty">You have not submitted any complaint yet.</div>
                                </c:when>
                                <c:otherwise>
                                    <div class="tbl">
                                        <table>
                                            <tr><th>Ticket</th><th>Category</th><th>Date</th><th>Status</th></tr>
                                            <c:forEach items="${tickets}" var="t" end="4">
                                                <%@ include file="includes/ticketInfo.jspf" %>
                                                <tr>
                                                    <td>#${t.ticketId}<small><c:out value="${t.title}"/></small></td>
                                                    <td><c:out value="${cat.categoryName}"/></td>
                                                    <td><fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></td>
                                                    <td><span class="pill ${stCls}">${stName}</span></td>
                                                </tr>
                                            </c:forEach>
                                        </table>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div>
                            <div class="card">
                                <c:choose>
                                    <c:when test="${empty latest}">
                                        <div class="ch">Latest Update</div>
                                        <div class="empty">No updates yet.</div>
                                    </c:when>
                                    <c:otherwise>
                                        <c:set var="t" value="${latest}"/>
                                        <%@ include file="includes/ticketInfo.jspf" %>
                                        <div class="ch">Latest Update <span class="pill ${stCls}">${stName}</span></div>
                                        <div class="lu">
                                            <div class="row"><b>#${t.ticketId} &middot; <c:out value="${t.title}"/></b><span class="pill ${prCls}"><c:out value="${cat.priorityLevel}"/></span></div>
                                            <div class="mut"><c:out value="${cat.categoryName}"/></div>
                                            <div class="mut">Submitted <fmt:formatDate value="${t.dateCreate}" pattern="dd MMM yyyy"/></div>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                            <div class="card">
                                <div class="ch">Quick Actions</div>
                                <a class="qa" href="NewComplaintServlet"><div class="i i-blue"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M12 8v8M8 12h8"/></svg></div><div><b>New Complaint</b><small>Report damage in your room</small></div></a>
                                <a class="qa" href="MyTicketsServlet"><div class="i i-amber"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="5" y="3" width="14" height="18" rx="2"/><path d="M9 8h6M9 12h6M9 16h4"/></svg></div><div><b>My Tickets</b><small>Track all your complaints</small></div></a>
                            </div>
                        </div>
                    </div>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>
