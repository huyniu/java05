package baitapss5;
import java.util.Random;
import java.util.Scanner;
public class Bt04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập độ dài chuỗi ngẫu nhiên (n): ");
        int n = scanner.nextInt();
        if (n < 1 || n > 1000) {
            System.out.println("Lỗi: Độ dài n phải nằm trong khoảng từ 1 đến 1000.");
        } else {
            String randomStr = generateRandomString(n);
            System.out.println("Chuỗi ngẫu nhiên (" + n + " ký tự):");
            System.out.println(randomStr);
        }

        scanner.close();
    }

    /**
     * Hàm tạo chuỗi ngẫu nhiên tối ưu hiệu suất
     */
    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);

        Random random = new Random();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());

            char randomChar = characters.charAt(index);
            sb.append(randomChar);
        }
        return sb.toString();
    }
}
