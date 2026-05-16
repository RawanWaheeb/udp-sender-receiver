import java.io.BufferedReader;
import java.io.FileReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPSender {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");


        BufferedReader reader = new BufferedReader(new FileReader("file.txt"));
        String line;

        System.out.println("Starting to send file content...");

        while ((line = reader.readLine()) != null) {
            byte[] buffer = line.getBytes();

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, ip, 5000);
            socket.send(packet);

            System.out.println("Sent: " + line);

            Thread.sleep(200);
        }

        System.out.println("File sent successfully!");
        reader.close();
        socket.close();
    }
}