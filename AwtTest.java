import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.*;

public class AwtTest {
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        
        JFrame frame = new JFrame("Simple Pane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200,800);
        frame.setLocationRelativeTo(null); 
        frame.setLayout(null); // Allows manual positioning
        frame.getContentPane().setBackground(Color.gray);
        //bxb_BlackB.setBackground(Color.BLACK);
        //bxb_BlackB.setSize(100,100);
        JPanel panel = new JPanel();
        panel.setBackground(Color.black);
        panel.setBounds(0, 0, 200, 100); 
        panel.setLayout(new GridBagLayout());
        JLabel lbl_fuckYou = new JLabel("Hello, Fuck you");
        //lbl_fuckYou.setBackground(Color.BLACK);
        lbl_fuckYou.setForeground(Color.GREEN);
        lbl_fuckYou.setFont(new Font("Ariel", Font.BOLD, 24));
        panel.add( lbl_fuckYou);

        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.black);
        panel1.setBounds(200, 100, 200, 100); 
        panel1.setLayout(new GridBagLayout());


        frame.add(panel);
        frame.add(panel1);

        ////frame.add(bxb_BlackB);
        frame.setVisible(true);
    });
    }
}
