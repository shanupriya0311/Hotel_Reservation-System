<%@ page import="java.util.List" %>
<%@ page import="com.kce.model.User" %>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Room Type</th>
    <th>Check-in</th>
    <th>Check-out</th>
    <th>Room No</th>
    <th>Remarks</th>
</tr>

<%
List<User> users = (List<User>) request.getAttribute("users");

if (users != null && !users.isEmpty()) {
    for (User u : users) {
%>
<tr>
    <td><%= u.getRecordid() %></td>
    <td><%= u.getUsername() %></td>
    <td><%= u.getRoomtype() %></td>
    <td><%= u.getCheckin() %></td>
    <td><%= u.getCheckout() %></td>
    <td><%= u.getRoomno() %></td>
    <td><%= u.getRemarks() %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="7">No records found</td>
</tr>
<%
}
%>

</table>
