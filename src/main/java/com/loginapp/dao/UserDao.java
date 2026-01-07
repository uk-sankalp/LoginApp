package com.loginapp.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class UserDao {

    private Connection getConnection() throws Exception{
        Class.forName("org.postgresql.Driver");
        InputStream in = getClass().getClassLoader()
                .getResourceAsStream("db.properties");
        Properties p=new Properties();
        p.load(in);
        return DriverManager.getConnection(
                p.getProperty("db.url"),
                p.getProperty("db.user"),
                p.getProperty("db.pass")
        );
    }
    public boolean validate(String u,String p){
    try(Connection con=getConnection()){
        PreparedStatement ps=con.prepareStatement("select * from users where username=? and password=?");
        ps.setString(1,u);
        ps.setString(2,p);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
    catch (Exception ex){
        ex.printStackTrace();
        return false;
    }
    }
    public boolean insert(String u,String p,String e){
        try(Connection con=getConnection()){
        PreparedStatement ps=con.prepareStatement("insert into users(username,password,email) values(?,?,?)");
        ps.setString(1,u);
        ps.setString(2,p);
        ps.setString(3,e);
        ps.executeUpdate();
        return true;
        }
        catch (Exception ex){
            ex.printStackTrace();
            return false;
        }
    }
}
