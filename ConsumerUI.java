import javax.swing.*;
import java.awt.*;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ConsumerUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Consumer");
        frame.setSize(400, 300);

        JTextArea area = new JTextArea();
        JButton btn = new JButton("Fetch Message");

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> {
            try {
                Socket socket = new Socket("localhost", 5000);

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                out.writeObject("CONSUMER");

                Message msg = (Message) in.readObject();

                if (msg != null) {
                    area.append("Processing: " + msg + "\n");
                    Thread.sleep(1000);
                    area.append("ACK SENT for Order " + msg.orderId + "\n\n");
                } else {
                    area.append("No messages available\n\n");
                }

                socket.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}