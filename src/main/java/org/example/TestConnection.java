package org.example;

import util.DbConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        try (Connection con = DbConnection.getConnection()) {
            System.out.println(" Connected to MySQL Workbench DB!");
        } catch (Exception e) {
            System.out.println(" Connection failed:");
            e.printStackTrace();
        }
    }
}