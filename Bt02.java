package baitapss5;

public class Bt02 {
    public static void main(String[] args) {
            int loopCount = 50000;

            long startTimeString = System.currentTimeMillis();
            String s = "Hello";
            for (int i = 0; i < loopCount; i++) {
                s += " World";
            }
            long durationString = System.currentTimeMillis() - startTimeString;
            System.out.println("Thời gian thực hiện với String: " + durationString + " ms");

            long startTimeBuilder = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder("Hello");
            for (int i = 0; i < loopCount; i++) {
                sb.append(" World");
            }
            long durationBuilder = System.currentTimeMillis() - startTimeBuilder;
            System.out.println("Thời gian thực hiện với StringBuilder: " + durationBuilder + " ms");
            long startTimeBuffer = System.currentTimeMillis();
            StringBuffer sbf = new StringBuffer("Hello");
            for (int i = 0; i < loopCount; i++) {
                sbf.append(" World");
            }
            long durationBuffer = System.currentTimeMillis() - startTimeBuffer;
            System.out.println("Thời gian thực hiện với StringBuffer: " + durationBuffer + " ms\n");

            System.out.println("Nhận xét:");
            System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới.");
            System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng.");
            System.out.println("- StringBuffer: Tương tự như StringBuilder nhưng an toàn với đa luồng, có thể chậm hơn một chút do đồng bộ hóa.");
        }
}
