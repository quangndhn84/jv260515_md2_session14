package session14;

import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
//        int number;
//        int multi = number * 5;
//        File file = new File("session14\\ExceptionDemo.java");
//        FileInputStream fis = new FileInputStream(file);
        /*
         * try{
         *   Khối lệnh cần xử lý exception
         * }catch(Ex1){
         *   Khối lệnh xử lý nếu ex1 xảy ra
         * }catch(ex2){
         *   Khối lệnh xử lý nếu ex2 xảy ra
         * }...
         * finally{
         *   Khối lệnh luôn được thực hiện dù có exception xảy ra hay không
         * }
         *
         * */
        Scanner scanner = new Scanner(System.in);
//        try {
//            System.out.println("Nhập vào số thứ nhất:");
//            //1. Nhập dữ liệu
//            //2. Chuyển từ kiểu String --> int
//            int firstNumber = Integer.parseInt(scanner.nextLine());
//            System.out.println("Nhập vào số thứ hai:");
//            int secondNumber = Integer.parseInt(scanner.nextLine());
//            int div = firstNumber / secondNumber;
//            System.out.println("Thương 2 số là: " + div);
//        }catch (ArithmeticException e1){
//            System.err.println("Lỗi toán học: không thể chia 0");
//            //Xử lý bằng cách in ra thương bằng 0
//            System.out.println("Thương 2 số là: 0");
//        }catch (NumberFormatException e2){
//            System.err.println("Không thể convert được dữ liệu sang số nguyên");
//            System.out.println("Thương 2 số là: 0");
//        }catch(Exception ex){
//    }
//        finally {
//            System.out.println("Kết thúc chương trình");
//        }
        try {
            System.out.println("Nhập vào số thứ nhất:");
            //1. Nhập dữ liệu
            //2. Chuyển từ kiểu String --> int
            int firstNumber = Integer.parseInt(scanner.nextLine());
            System.out.println("Nhập vào số thứ hai:");
            int secondNumber = Integer.parseInt(scanner.nextLine());
            int div = firstNumber / secondNumber;
            System.out.println("Thương 2 số là: " + div);
        } catch (Exception ex) {
            System.err.println("Có lỗi xảy ra, không thể thực hiện phép chia");
            ex.fillInStackTrace();
            ex.printStackTrace();
            System.out.println(ex.getMessage());
        } finally {
            System.out.println("Kết thúc chương trình");
        }


    }
}
