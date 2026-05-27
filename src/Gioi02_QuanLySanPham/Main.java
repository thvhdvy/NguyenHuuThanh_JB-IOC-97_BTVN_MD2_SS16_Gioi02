package Gioi02_QuanLySanPham;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Product> products = new ArrayList<>();
        products.add(new Product("Product 1", 100.00));
        products.add(new Product("Product 2", 200.00));
        products.add(new Product("Product 3", 300.00));
        products.add(new Product("Product 4", 400.00));
        products.add(new Product("Product 5", 500.00));
        boolean flag = true;
        ProductProcessorImpl productProcessor = new ProductProcessorImpl();
        while (flag) {
            mainMenu();
            int n;
            while(true) {
                try
                {
                    n = Integer.parseInt(input.nextLine());
                    break;
                }
                catch (NumberFormatException e)
                {
                    System.out.print("Lua chon: ");
                }
            }
            switch (n) {
                case 1:
                    if(productProcessor.hasExpensiveProduct(products))
                    {
                        System.out.println("Danh sach san pham co gia > 100: ");
                        Predicate<Product> expensive = p -> p.getPrice() > 100;
                        products.stream().filter(expensive).forEach(System.out::println);
                        break;
                    }
                    else
                    {
                        System.out.println("Khong co san pham dat tien !");
                    }
                    break;
                case 2:
                    System.out.print("Tong gia tri san pham: ");
                    System.out.println(productProcessor.calculateTotalValue(products));
                    break;
                case 3:
                    System.out.println("Danh sach san pham: ");
                    productProcessor.printProductList(products);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }
        }
    }

    public static void mainMenu() {
        System.out.println("----- HE THONG QUAN LY SAN PHAM -----");
        System.out.println("1. Kiem tra co san pham > 100 hay khong");
        System.out.println("2. Tinh tong gia tri san pham");
        System.out.println("3. In toan bo danh sach san pham");
        System.out.println("0. Thoat");
        System.out.println("-------------------------------------");
        System.out.print("Lua chon cua ban: ");
    }
}
