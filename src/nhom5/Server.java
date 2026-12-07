package nhom5;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class Server {

    public static void gioiThieuNhom() {
        String[] thanhVien = {
            "Ngô Quang Trường",
            "Nguyễn Thị Yến Vi",
            "Lê Bá Chiến"
        };
        System.out.println("====================================================");
        System.out.println("     MÔN HỌC: LẬP TRÌNH MẠNG - ĐỀ TÀI SỐ 2 (UDP)    ");
        System.out.println("     THÀNH VIÊN NHÓM THỰC HIỆN:                     ");
        for (int i = 0; i < thanhVien.length; i++) {
            System.out.println("       " + (i + 1) + ". " + thanhVien[i]);
        }
        System.out.println("====================================================");
    }

    // Hàm xóa khoảng trắng thừa và viết hoa chữ cái đầu mỗi từ
    public static String chuanHoaChuoi(String input) {
        if (input == null) {
            return "";
        }
        String trimmed = input.trim().replaceAll("\\s+", " ");
        if (trimmed.isEmpty()) {
            return "";
        }

        String[] words = trimmed.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                String capitalized = Character.toUpperCase(word.charAt(0))
                        + word.substring(1).toLowerCase();
                result.append(capitalized);
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        gioiThieuNhom();
        int port = 2005;

        try (DatagramSocket serverSocket = new DatagramSocket(port)) {
            System.out.println("Server UDP Đề tài 2 đang chạy tại cổng " + port + "...");
            byte[] receiveBuffer = new byte[4096];

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String clientMsg = new String(
                        receivePacket.getData(),
                        0,
                        receivePacket.getLength(),
                        StandardCharsets.UTF_8
                );

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                System.out.println("\nNhận từ Client [" + clientAddress.getHostAddress() + ":" + clientPort + "]: \"" + clientMsg + "\"");

                String response = chuanHoaChuoi(clientMsg);
                System.out.println("Kết quả chuẩn hóa gửi lại: \"" + response + "\"");

                byte[] sendData = response.getBytes(StandardCharsets.UTF_8);
                DatagramPacket sendPacket = new DatagramPacket(
                        sendData,
                        sendData.length,
                        clientAddress,
                        clientPort
                );
                serverSocket.send(sendPacket);
            }
        } catch (IOException e) {
            System.err.println("Lỗi Server UDP: " + e.getMessage());
        }
    }
}
