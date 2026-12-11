<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'admin'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="dashboard"/>
<c:set var="cOpen" value="${0}"/>
<c:set var="cResolved" value="${0}"/>
<c:forEach items="${tickets}" var="t">
    <c:if test="${t.statusId eq 3}"><c:set var="cResolved" value="${cResolved + 1}"/></c:if>
    <c:if test="${t.statusId ne 3}"><c:set var="cOpen" value="${cOpen + 1}"/></c:if>
</c:forEach>
<c:set var="maxCat" value="${0}"/>
<c:forEach items="${categories}" var="cc">
    <c:set var="n" value="${0}"/>
    <c:forEach items="${tickets}" var="t"><c:if test="${t.categoryId eq cc.categoryId}"><c:set var="n" value="${n + 1}"/></c:if></c:forEach>
    <c:if test="${n gt maxCat}"><c:set var="maxCat" value="${n}"/></c:if>
</c:forEach>
<c:set var="maxBlock" value="${0}"/>
<c:forEach items="${blockStats}" var="b">
    <c:if test="${b.avgDays gt maxBlock}"><c:set var="maxBlock" value="${b.avgDays}"/></c:if>
</c:forEach>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Admin Dashboard - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app admin">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>Admin Dashboard</b><small>Home / Dashboard</small></div></div>
                <div class="body">
                    <div class="kpis">
                        <a class="k" href="ManageTicketsServlet"><div class="i i-slate"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="5" y="3" width="14" height="18" rx="2"/><path d="M9 8h6M9 12h6M9 16h4"/></svg></div><div><b>${fn:length(tickets)}</b><span>Total Tickets</span><small>all complaints</small></div></a>
                        <a class="k hl" href="ManageTicketsServlet"><div class="i i-amber"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg></div><div><b style="color:#ea6a0a">${cOpen}</b><span>Open Tickets</span><small>pending + in progress</small></div></a>
                        <a class="k" href="ManageTicketsServlet?status=3"><div class="i i-green"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M8 12l3 3 5-6"/></svg></div><div><b style="color:#15803d">${cResolved}</b><span>Resolved</span><small>repairs completed</small></div></a>
                        <div class="k"><div class="i i-sky"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 20V10M10 20V4M16 20v-7M22 20H2"/></svg></div><div><b style="color:#1d4ed8"><c:choose><c:when test="${empty avgResolutionDays}">-</c:when><c:otherwise><fmt:formatNumber value="${avgResolutionDays}" maxFractionDigits="1"/> d</c:otherwise></c:choose></b><span>Avg Resolution Time</span><small>all blocks</small></div></div>
                    </div>
                    <div class="two">
                        <div class="card">
                            <div class="ch">Average Resolution Time per Block <span class="mut n">days</span></div>
                            <div class="cb">
                                <c:choose>
                                    <c:when test="${empty blockStats}"><div class="empty">No resolved tickets yet.</div></c:when>
                                    <c:otherwise>
                                        <c:forEach items="${blockStats}" var="b">
                                            <div class="hbar"><span><c:out value="${b.block}"/></span><div class="track"><i style="width:${maxBlock gt 0 ? b.avgDays * 100 / maxBlock : 0}%"></i></div><span><fmt:formatNumber value="${b.avgDays}" maxFractionDigits="1"/> days</span></div>
                                        </c:forEach>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                        <div class="card">
                            <div class="ch">Volume of Tickets by Category <span class="mut n">Total: ${fn:length(tickets)}</span></div>
                            <div class="cb">
                                <c:choose>
                                    <c:when test="${empty categories}"><div class="empty">No categories found.</div></c:when>
                                    <c:otherwise>
                                        <c:forEach items="${categories}" var="cc">
                                            <c:set var="n" value="${0}"/>
                                            <c:forEach items="${tickets}" var="t"><c:if test="${t.categoryId eq cc.categoryId}"><c:set var="n" value="${n + 1}"/></c:if></c:forEach>
                                            <div class="hbar wide"><span><c:out value="${cc.categoryName}"/></span><div class="track"><i style="width:${maxCat gt 0 ? n * 100 / maxCat : 0}%"></i></div><span>${n}</span></div>
                                        </c:forEach>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                    <div class="card">
                        <div class="ch">Technician Performance</div>
                        <c:choose>
                            <c:when test="${empty technicianStats}"><div class="empty">No technician data yet.</div></c:when>
                            <c:otherwise>
                                <div class="tbl">
                                    <table>
                                        <tr><th>Technician</th><th>Department</th><th>Assigned</th><th>Resolved</th><th>Avg Resolution Time</th></tr>
                                        <c:forEach items="${technicianStats}" var="ts">
                                            <tr>
                                                <td><c:out value="${ts.name}"/></td>
                                                <td><c:out value="${ts.department}"/></td>
                                                <td>${ts.assigned}</td>
                                                <td>${ts.resolved}</td>
                                                <td><c:choose><c:when test="${empty ts.avgDays}">-</c:when><c:otherwise><fmt:formatNumber value="${ts.avgDays}" maxFractionDigits="1"/> days</c:otherwise></c:choose></td>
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
