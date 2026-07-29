package session14;

import java.util.Scanner;

public class ValidateData {
    public static int inputInteger(Scanner scanner){
        System.out.println("Nhập vào một số nguyên:");
        do {
            String inputData = scanner.nextLine();
            try {
                int number = Integer.parseInt(inputData);
                return number;
            }catch (Exception e){
                System.err.println("Dữ liệu đầu vào không phải số nguyên, vui lòng nhập lại");
            }
        }while(true);
    }
}
