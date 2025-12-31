package com.kce.service;
import com.kce.model.*;
import com.kce.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdduserServlet")
public class AdduserServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps =
	                con.prepareStatement("SELECT * FROM `user`");
	              ResultSet rs = ps.executeQuery();
                  List<User> userList = new ArrayList<>();
	        while (rs.next()) {
	            User u = new User();
	            u.setRecordid(rs.getInt("Recordid"));
	            u.setUsername(rs.getString("username"));
	            u.setRoomtype(rs.getString("roomtype"));
	            u.setCheckin(rs.getString("checkin"));
	            u.setCheckout(rs.getString("checkout"));
	            u.setRoomno(rs.getString("roomno"));
	            u.setRemarks(rs.getString("remarks"));

	            userList.add(u);
	        }
	       
	        rs.close();
	        ps.close();
	        con.close();
	        request.setAttribute("users", userList);
  
	        RequestDispatcher rd =
	                request.getRequestDispatcher("viewCustomer.jsp");
	        rd.forward(request, response);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {
            String id = request.getParameter("Recordid");
            String name = request.getParameter("username");
            String roomtype = request.getParameter("roomtype");
            String checkin = request.getParameter("checkin");
            String checkout = request.getParameter("checkout");
            String roomno = request.getParameter("roomno");
            String remark = request.getParameter("remarks");

            System.out.println("Form data:");
            System.out.println(id + ", " + name + ", " + roomtype + ", " +
                               checkin + ", " + checkout + ", " + roomno + ", " + remark);
        	Connection con = DBConnection.getConnection();
            String sql =
                "INSERT INTO `user` (Recordid, username, roomtype, checkin, checkout, roomno, remarks) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));
            ps.setString(2, name);
            ps.setString(3, roomtype);
            ps.setString(4, checkin);
            ps.setString(5, checkout);
            ps.setString(6, roomno);
            ps.setString(7, remark);

            int rows = ps.executeUpdate();
            RequestDispatcher rd=request.getRequestDispatcher("sucess.jsp");
            rd.forward(request, response);
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            RequestDispatcher rd=request.getRequestDispatcher("error.jsp");
            rd.forward(request, response);     
        }
    }

}
