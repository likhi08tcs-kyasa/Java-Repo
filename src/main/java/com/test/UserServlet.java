package com.test;

import java.io.*;
import java.sql.*;
import javax.crypto.Cipher;
import javax.servlet.http.*;

public class UserServlet extends HttpServlet {
    private static final String DB_PASSWORD = "admin123";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String host = req.getParameter("host");
        String file = req.getParameter("file");

        try {
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", DB_PASSWORD);
            Statement st = conn.createStatement();
            st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
            Cipher.getInstance("DES");
        } catch (Exception e) {
            e.printStackTrace();
        }

        Runtime.getRuntime().exec("ping -c 1 " + host);

        BufferedReader br = new BufferedReader(new FileReader("/data/" + file));
        resp.getWriter().println(br.readLine());

        resp.getWriter().println("<h1>Hello " + name + "</h1>");
    }
}
