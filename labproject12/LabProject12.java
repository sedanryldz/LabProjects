
package labproject12;

import javax.swing.*;
import java.awt.*;
public class LabProject12 {

    static int minute = 0;
    static int second = 0;
    static int counter = 0;
    static JLabel saat = new JLabel(" 00:00");
    
    public static void main(String[] args) {
        
        JFrame f = new JFrame("Clock");

        JPanel anaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        JPanel solPanel = new JPanel(new GridLayout(7, 1, 5, 5));

        JLabel label1 = new JLabel(" Elapsed Time");
        JLabel label2 = new JLabel(" Controls");
        JButton btn1 = new JButton("Start");
        JButton btn2 = new JButton("Stop");
        JButton btn3 = new JButton("Record");
        JButton btn4 = new JButton("Restart");

        JLabel l1 = new JLabel("");
        JLabel l2 = new JLabel("");
        JLabel l3 = new JLabel("");

        saat.setFont(new Font("Arial", Font.BOLD, 30));

        solPanel.add(label1);
        solPanel.add(saat);
        solPanel.add(label2);
        solPanel.add(btn1);
        solPanel.add(btn2);
        solPanel.add(btn3);
        solPanel.add(btn4);

        JPanel sagPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        JLabel label3 = new JLabel(" Recorded Times");
        JTextArea area = new JTextArea(8,15); 
        area.setEditable(false);
        JScrollPane pane = new JScrollPane(area);

       
        sagPanel.add(label3);
        sagPanel.add(pane);
        

        anaPanel.add(solPanel);
        anaPanel.add(sagPanel);

        Timer timer = new Timer(1000, e -> {
            saatFonk();
        });

        btn1.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        btn2.addActionListener(e -> {
            if (timer.isRunning()) {
                timer.stop();
            }
        });

        btn3.addActionListener(e -> {
            counter++;
            String value = saat.getText().trim();
            area.append(counter + "  " + value + "\n");
        });

        btn4.addActionListener(e -> {
            timer.stop();
            second = 0;
            minute = 0;
            counter = 0;
            saat.setText(" 00:00");
            area.setText("");
            timer.start();
        });

        f.add(anaPanel);
        f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        
        
    }
    
    public static void saatFonk() {
        secondFonk();
    }

    public static void secondFonk() {
        second++;
        if (second == 60) {
            second = 0;
            minute++;
        }
        saat.setText(String.format(" %02d:%02d", minute, second));
    }
}
