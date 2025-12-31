<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="AdduserServlet" method="post">
	Enter RoomId:
		<input type="text" name="Recordid"><br>
	Enter UserName:
	 <input type="text" name="username">
			<br>
	Enter RoomType[AC/Normal]:
			 <input type="text" name="roomtype"><br>
	Enter CheckIn Date:
		<input type="text" name="checkin"><br>
	Enter CheckOut Date:
	   <input type="text"
			name="checkout"><br>
	Enter Room No: 
	 <input type="text" name="roomno"> <br>
	 Enter Remarks:
	 <input  type="text" name="remarks">
	 <br>
		<button type="submit">Add</button>
	</form>
</body>
</html>