package com.loginapp.service;

import com.loginapp.dao.UserDao;

public class UserService {
    UserDao dao=new UserDao();
    public boolean login(String u,String p){
        return dao.validate(u,p);
    }
    public boolean register(String u,String p,String e){
        if(u.length()<4 || p.length()<4){
            return false;
        }
        return dao.insert(u,p,e);
    }
}
