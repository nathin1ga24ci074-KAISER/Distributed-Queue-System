import java.io.*;
import java.net.*;
import java.util.*;

public class QueueServer {
    private static Queue<Message> queue = new LinkedList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Queue Server Started...");

        while (true) {
            Socket socket = serverSocket.accept();
            new Thread(() -> handleClient(socket)).start();
        }
    }

    private static synchronized void handleClient(Socket socket) {
        try {
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

            String type = (String) in.readObject();

            if (type.equals("PRODUCER")) {
                Message msg = (Message) in.readObject();
                queue.add(msg);
                saveToFile(msg);
                System.out.println("[QUEUE] Stored: " + msg);

            } else if (type.equals("CONSUMER")) {
                Message msg = queue.poll();

                if (msg != null) {
                    out.writeObject(msg);
                    System.out.println("[QUEUE] Sent to Consumer: " + msg);
                } else {
                    out.writeObject(null);
                }
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void saveToFile(Message msg) {
        try (FileWriter fw = new FileWriter("messages.txt", true)) {
            fw.write(msg.toString() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}