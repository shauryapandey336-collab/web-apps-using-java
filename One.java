
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class One {

    public static void main(String[] args) {
        JFrame f1 = new JFrame("first view");
        f1.setSize(400, 400);
        f1.setVisible(true);
        f1.setLocationRelativeTo(null);
        f1.setLayout(null);

        // Label
        JLabel lbl = new JLabel("Hello, this is my first Java GUI!");
        lbl.setBounds(80, 50, 250, 30);

        f1.add(lbl);

        f1.setVisible(true);

        //to add field
        JTextField t1=new JTextField();
        f1.add(t1);
        t1.setBounds(100,100,200,30);

       

        // JButton btn = new JButton("Click Me");
        // btn.setBounds(130, 120, 120, 35);

        // f1.add(lbl);
        // f1.add(btn);

        // f1.setVisible(true);

    }
}
