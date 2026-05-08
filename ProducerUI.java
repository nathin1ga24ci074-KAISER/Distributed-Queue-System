import javax.swing.*;
import java.awt.*;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ProducerUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Producer - Send Order");
        frame.setSize(300, 300);
        frame.setLayout(new GridLayout(5, 2));

        JTextField idField = new JTextField();
        JTextField userField = new JTextField();
        JTextField itemField = new JTextField();
        JTextField amountField = new JTextField();

        JButton sendBtn = new JButton("Send Order");

        frame.add(new JLabel("Order ID"));
        frame.add(idField);
        frame.add(new JLabel("User"));
        frame.add(userField);
        frame.add(new JLabel("Item"));
        frame.add(itemField);
        frame.add(new JLabel("Amount"));
        frame.add(amountField);
        frame.add(sendBtn);

        sendBtn.addActionListener(e -> {
            try {
                Socket socket = new Socket("localhost", 5000);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

                out.writeObject("PRODUCER");

                Message msg = new Message(
                        Integer.parseInt(idField.getText()),
                        userField.getText(),
                        itemField.getText(),
                        Double.parseDouble(amountField.getText())
                );

                out.writeObject(msg);

                JOptionPane.showMessageDialog(frame, "Order Sent!");
                socket.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}