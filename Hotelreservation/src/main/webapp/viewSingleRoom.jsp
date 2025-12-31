<%@ page import="com.kce.model.User" %>

<%
User u = (User) request.getAttribute("user");
%>

<h2>Room Details</h2>

<% if (u != null) { %>
<table border="1" cellpadding="10">
    <tr><th>ID</th><td><%= u.getRecordid() %></td></tr>
    <tr><th>Name</th><td><%= u.getUsername() %></td></tr>
    <tr><th>Room Type</th><td><%= u.getRoomtype() %></td></tr>
    <tr><th>Check-in</th><td><%= u.getCheckin() %></td></tr>
    <tr><th>Check-out</th><td><%= u.getCheckout() %></td></tr>
    <tr><th>Room No</th><td><%= u.getRoomno() %></td></tr>
    <tr><th>Remarks</th><td><%= u.getRemarks() %></td></tr>
</table>
<% } else { %>
<h3>No room found</h3>
<% } %>
