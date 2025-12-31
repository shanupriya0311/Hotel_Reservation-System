package com.kce.service;

import com.kce.model.User;
import com.kce.util.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewRoomServlet")
public class ViewRoomServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String recordId = 
                    request.getParameter("no");

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM `user` WHERE roomno = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, recordId);

            ResultSet rs = ps.executeQuery();

            User user = null;

            if (rs.next()) {
                user = new User();
                user.setRecordid(rs.getInt("Recordid"));
                user.setUsername(rs.getString("username"));
                user.setRoomtype(rs.getString("roomtype"));
                user.setCheckin(rs.getString("checkin"));
                user.setCheckout(rs.getString("checkout"));
                user.setRoomno(rs.getString("roomno"));
                user.setRemarks(rs.getString("remarks"));
            }

            rs.close();
            ps.close();
            con.close();

            request.setAttribute("user", user);

            RequestDispatcher rd =
                    request.getRequestDispatcher("viewSingleRoom.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
