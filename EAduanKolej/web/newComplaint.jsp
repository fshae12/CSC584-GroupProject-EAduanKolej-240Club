<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:if test="${sessionScope.role ne 'student'}"><c:redirect url="login.jsp"/></c:if>
<c:set var="active" value="complaint"/>
<c:set var="s" value="${not empty student ? student : sessionScope.loggedInUser}"/>
<jsp:useBean id="now" class="java.util.Date"/>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>New Complaint - E-Aduan Kolej</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="app student">
            <%@ include file="includes/sidebar.jspf" %>
            <div class="mn">
                <div class="hdr"><div><b>New Complaint</b><small>Home / New Complaint</small></div></div>
                <div class="body">
                    <c:if test="${not empty errorMessage}">
                        <div class="alert bad"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <form action="NewComplaintServlet" method="post">
                        <div class="sec-card">
                            <div class="sec-h">1.0 Reporter Details</div>
                            <div class="sec-b kv">
                                <div><span>Student name</span><c:out value="${s.studentName}"/></div>
                                <div><span>Matric no.</span><c:out value="${s.matrikNo}"/></div>
                                <div><span>Phone no.</span><c:out value="${s.studentPhoneNo}"/></div>
                                <div><span>Room</span><c:out value="${room.roomName}"/></div>
                                <div><span>Block</span><c:out value="${room.block}"/></div>
                                <div><span>Date created</span><fmt:formatDate value="${now}" pattern="dd MMM yyyy"/></div>
                            </div>
                        </div>
                        <div class="sec-card">
                            <div class="sec-h">2.0 Damage Details</div>
                            <div class="sec-b">
                                <label class="lbl" for="categoryId">Category <i>*</i></label>
                                <select class="field" id="categoryId" name="categoryId" required>
                                    <option value="">-- Please select --</option>
                                    <c:forEach items="${categories}" var="cc">
                                        <option value="${cc.categoryId}" ${param.categoryId eq cc.categoryId ? 'selected' : ''}><c:out value="${cc.categoryName}"/></option>
                                    </c:forEach>
                                </select>
                                <label class="lbl" for="title">Title <i>*</i></label>
                                <input class="field" type="text" id="title" name="title" maxlength="100" value="${fn:escapeXml(param.title)}" placeholder="e.g. Lampu bilik tidak menyala" required>
                                <label class="lbl" for="description">Description <i>*</i></label>
                                <textarea class="field" id="description" name="description" rows="4" maxlength="1000" placeholder="Describe the damage, e.g. which item and since when" required><c:out value="${param.description}"/></textarea>
                                <div class="info">Priority and department are set automatically from the category you choose.</div>
                            </div>
                        </div>
                        <div class="btn-row"><a class="btn outline" href="StudentDashboardServlet">Back</a><button class="btn" type="submit">Submit Complaint</button></div>
                    </form>
                </div>
                <%@ include file="includes/footer.jspf" %>
            </div>
        </div>
    </body>
</html>

