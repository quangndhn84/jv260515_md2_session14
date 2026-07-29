package session14;

import java.util.Scanner;

public class Thow_Throws {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số thứ nhất:");
        int firstNumber = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào số thứ hai:");
        int secondNumber = Integer.parseInt(scanner.nextLine());

        int div = divNumbers(firstNumber, secondNumber);
        System.out.println("Thương 2 số là: " + div);
    }
    public void test() throws ArithmeticException{
        Exception_Throw ex = new Exception_Throw();
        int number = ex.divNumbers(5,0);
    }
    public static int divNumbers(int firstNumber, int secondNumber) throws ArithmeticException {
        if (secondNumber == 0) {
            throw new RuntimeException("Lỗi chia cho 0");
        }
        return firstNumber / secondNumber;
    }
}
