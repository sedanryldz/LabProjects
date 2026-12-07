
package labproject11;

import javax.swing.*;
import java.awt.*;
public class trafficPanel extends JPanel{
    
    static Timer timer;
    static int aktifIsik = 1; 
    static int kalanSure = 10;
    static String durumYazisi = "RED (10)";
    
    public trafficPanel() {
        timer = new Timer(1000, (e) -> {
            kalanSure--;

            if (kalanSure == 0) {
                if (aktifIsik == 1) {         
                    aktifIsik = 2;
                    kalanSure = 3;
                } else if (aktifIsik == 2) {   
                    aktifIsik = 3;
                    kalanSure = 7;
                } else {                       
                    aktifIsik = 1;
                    kalanSure = 10;
                }
            }

            yaziyiGuncelle();
            repaint(); 
        });

        timer.start();
    }
    
    private static void yaziyiGuncelle() {
        if (aktifIsik == 1) {
            durumYazisi = "RED (" + kalanSure + ")";
        } else if (aktifIsik == 2) {
            durumYazisi = "YELLOW (" + kalanSure + ")";
        } else {
            durumYazisi = "GREEN (" + kalanSure + ")";
        }
    }
    

    public static void main(String[] args) {
        JFrame f = new JFrame("Traffic Light Controller");
        trafficPanel p = new trafficPanel();
        JButton buton = new JButton("Restart");

        buton.addActionListener((e) -> {
            aktifIsik = 1;
            kalanSure = 10;
            yaziyiGuncelle();
            timer.restart(); 
            p.repaint();     
        });

        p.setLayout(new BorderLayout());
        p.add(buton, BorderLayout.SOUTH);

        f.add(p);
        f.setSize(300, 400);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        
        
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(100, 20, 100, 230);

        g.setColor(aktifIsik == 1 ? Color.RED : new Color(90, 20, 20));
        g.fillOval(125, 35, 50, 50);

        g.setColor(aktifIsik == 2 ? Color.YELLOW : new Color(95, 90, 20));
        g.fillOval(125, 100, 50, 50);

        g.setColor(aktifIsik == 3 ? Color.GREEN : new Color(20, 80, 20));
        g.fillOval(125, 165, 50, 50);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString(durumYazisi, 110, 290);
    }
    
}
