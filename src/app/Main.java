package app;

import database.ConfigDB;

import view.Menu;

import java.sql.Connection;


public class Main {
    public static void main(String[] args) {
        Connection connection = ConfigDB.openConnection();
        Menu menu = new Menu();
        menu.displayMainMenu();
        ConfigDB.closeConnection();
    }
}
