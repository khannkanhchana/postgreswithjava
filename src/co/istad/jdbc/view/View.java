package co.istad.jdbc.view;

import co.istad.jdbc.model.Product;
import co.istad.jdbc.model.Product;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class View {
    public static void printAppMenu() {
        System.out.println("Welcome to JDBC System");
        System.out.println("--------------");
        System.out.println("""
                1. List Item
                2. Add Item
                3. Update Item
                4. Delete Item
                5. Exit
                """);
    }
    public static void table(Product products) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("CODE");
        table.addCell("NAME");
        table.addCell("PRICE");
        table.addCell("QTY");
        table.addCell("IS_DELETED");

        table.addCell(String.valueOf(products.getId()));
        table.addCell(products.getCode());
        table.addCell(products.getName());
        table.addCell(products.getPrice().toString());
        table.addCell(String.valueOf(products.getQty()));
        table.addCell(String.valueOf(products.getDeleted()));

        print(table.render(), true);
    }


    public static void table(List<Product> productList) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("CODE");
        table.addCell("NAME");
        table.addCell("PRICE");
        table.addCell("QTY");
        table.addCell("IS_DELETED");

        for (Product products : productList) {
            table.addCell(String.valueOf(products.getId()));
            table.addCell(products.getCode());
            table.addCell(products.getName());
            table.addCell(products.getPrice().toString());
            table.addCell(String.valueOf(products.getQty()));
            table.addCell(String.valueOf(products.getDeleted()));
        }

        print(table.render(), true);
    }

    public static void print(String text, boolean b){
        System.out.println(text);
    }
}