import java.util.Scanner;

public class ArithmeticOperators {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Khai báo
        System.out.println("Nhập firstNumber: ");
        int firstNumber = scanner.nextInt();

        System.out.println("Nhập secondNumber: ");
        int secondNumber = scanner.nextInt();

        //Thực hiện các phép toán
        int tong = firstNumber + secondNumber;
        int hieu = firstNumber - secondNumber;
        int tich = firstNumber * secondNumber;
        int thuong = firstNumber / secondNumber;
        int PhanDu = firstNumber % secondNumber;

        //In ra màn hình
        System.out.println("\n--- Kết quả ---");
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = " + tong);
        System.out.println("Hiệu = " + hieu);
        System.out.println("Tích = " + tich);
        System.out.println("Thương = " + thuong);
        System.out.println("Phần dư = " + PhanDu);

        scanner.close();
    }
}
