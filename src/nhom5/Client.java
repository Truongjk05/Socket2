package nhom5;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        String serverIP = "127.0.0.1"; // Đổi thành IP máy Server nếu chạy 2 máy khác nhau
        int port = 2005;

        try (DatagramSocket clientSocket = new DatagramSocket();
             Scanner scanner = new Scanner(System.in, "UTF-8")) {

            InetAddress serverAddress = InetAddress.getByName(serverIP);

            System.out.println("====================================================");
            System.out.println("   CLIENT UDP - ĐỀ TÀI 2: CHUẨN HÓA CHUỖI KÝ TỰ     ");
            System.out.println("====================================================");
            System.out.println("- Nhập chuỗi bất kỳ để Server xóa khoảng trắng thừa");
            System.out.println("  và viết hoa chữ cái đầu của từng từ.");
            System.out.println("- Nhập 'exit' để thoát chương trình.");

            byte[] receiveBuffer = new byte[4096];

            while (true) {
                System.out.print("\nNhập chuỗi gửi Server: ");
                String message = scanner.nextLine();

                if ("exit".equalsIgnoreCase(message.trim())) {
                    System.out.println("Đã thoát chương trình.");
                    break;
                }

                byte[] sendData = message.getBytes(StandardCharsets.UTF_8);
                DatagramPacket sendPacket = new DatagramPacket(
                        sendData,
                        sendData.length,
                        serverAddress,
                        port
                );
                clientSocket.send(sendPacket);

                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                clientSocket.receive(receivePacket);

                String response = new String(
                        receivePacket.getData(),
                        0,
                        receivePacket.getLength(),
                        StandardCharsets.UTF_8
                );

                System.out.println("Server trả về -> \"" + response + "\"");
            }
        } catch (IOException e) {
            System.err.println("Lỗi Client UDP: " + e.getMessage());
        }
    }
}
