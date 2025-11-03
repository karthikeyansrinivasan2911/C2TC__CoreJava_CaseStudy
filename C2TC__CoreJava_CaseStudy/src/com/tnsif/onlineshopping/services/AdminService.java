package com.tnsif.onlineshopping.services;

import com.tnsif.onlineshopping.entities.Admin;
import java.util.*;

public class AdminService {
    private static List<Admin> admins = new ArrayList<>();

    public void addAdmin(Admin admin) { admins.add(admin); }
    public List<Admin> getAllAdmins() { return admins; }
}