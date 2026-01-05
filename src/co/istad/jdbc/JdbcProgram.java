package co.istad.jdbc;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.dao.ProductDaoImpl;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.view.View;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class JdbcProgram {

    public static void main(String[] args) {
        Scanner cin=new Scanner(System.in);
        DbConfig.init();
        Connection conn = DbConfig.getInstance();
//        System.out.println(conn);
        do {
            View.printAppMenu();
            int menu= InputUtil.getInteger("Enter your option: ");
            switch (menu){
                case 1-> {
                    System.out.println("List Item");
                    List<Product> itemList=new ProductDaoImpl().findAll();
                    View.table(itemList);
                }
                case 2-> System.out.println("Add Item");
                case 4-> System.out.println("Delete Item");
                case 0-> System.exit(0);
                default -> System.out.println("Invalid option");
            }
        }while (true);

    }
}
