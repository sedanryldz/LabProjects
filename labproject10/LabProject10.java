package labproject10;

import javax.swing.*;
import java.awt.*;

public class LabProject10 {

    static int totalFee = 0;

    public static void main(String[] args) {

        JFrame f = new JFrame("Workshop Registration");
        f.setLayout(new BorderLayout(10, 10));

        // 3 Sütunlu Ana Panel (Sol, Orta, Sağ)
        JPanel main_p = new JPanel(new GridLayout(1, 3, 15, 0));

        // --- 1. SÜTUN (Sol Panel) ---
        JPanel left_p = new JPanel(new GridLayout(6, 1, 5, 5));
        JTextField name = new JTextField(12);
        String[] liste = {"", "Robotics: 150TL", "Design: 100TL", "Coding: 120TL"};
        JComboBox<String> box = new JComboBox<>(liste);

        left_p.add(new JLabel("Participant name"));
        left_p.add(name);
        left_p.add(new JLabel("Workshop"));
        left_p.add(box);
        left_p.add(new JLabel("")); // Alt satırı dengelemek için boş etiket
        left_p.add(new JLabel("")); // Alt satırı dengelemek için boş etiket

        // --- 2. SÜTUN (Orta Panel) ---
        JPanel mid_p = new JPanel(new GridLayout(6, 1, 5, 2));

        JRadioButton btn1 = new JRadioButton("Morning");
        JRadioButton btn2 = new JRadioButton("Afternoon");
        ButtonGroup group = new ButtonGroup();
        group.add(btn1);
        group.add(btn2);

        JPanel radio_p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radio_p.add(btn1);
        radio_p.add(btn2);

        JCheckBox c_box = new JCheckBox("Materials kit (+30 TL)");
        JLabel total = new JLabel("Total fee: 0 TL");
        total.setFont(new Font("Arial", Font.BOLD, 12));

        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");
        JPanel btn_p = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        btn_p.add(confirm);
        btn_p.add(clear);

        mid_p.add(new JLabel("Session"));
        mid_p.add(radio_p);
        mid_p.add(new JLabel("Optional materials"));
        mid_p.add(c_box);
        mid_p.add(total);
        mid_p.add(btn_p);

        // --- 3. SÜTUN (Sağ Panel - Özet) ---
        JPanel right_p = new JPanel(new BorderLayout(5, 5));
        JTextArea summaryArea = new JTextArea(6, 15);
        summaryArea.setEditable(false);
        JScrollPane pane = new JScrollPane(summaryArea);

        right_p.add(new JLabel("Registration summary"), BorderLayout.NORTH);
        right_p.add(pane, BorderLayout.CENTER);

        // 3 sütunu ana panele ekleme
        main_p.add(left_p);
        main_p.add(mid_p);
        main_p.add(right_p);

        // Alt Uyarı Paneli
        JPanel bottom_p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel warning = new JLabel(" ");
        warning.setForeground(Color.RED);
        bottom_p.add(warning);

        f.add(main_p, BorderLayout.CENTER);
        f.add(bottom_p, BorderLayout.SOUTH);

        f.setSize(680, 260);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
        f.setVisible(true);

        // --- OLAY DİNLEYİCİLERİ (Listeners) ---
        box.addItemListener(e -> {
            int index = box.getSelectedIndex();
            if (index == 0) {
                totalFee = 0;
            } else {
                int base = (index == 1) ? 150 : (index == 2) ? 100 : 120;
                totalFee = base + (c_box.isSelected() ? 30 : 0);
            }
            total.setText("Total fee: " + totalFee + " TL");
        });

        c_box.addItemListener(e -> {
            int index = box.getSelectedIndex();
            if (index == 0) {
                totalFee = 0;
            } else {
                int base = (index == 1) ? 150 : (index == 2) ? 100 : 120;
                totalFee = base + (c_box.isSelected() ? 30 : 0);
            }
            total.setText("Total fee: " + totalFee + " TL");
        });

        confirm.addActionListener(e -> {
            if (name.getText().isBlank()) {
                warning.setText("Enter a participant name.");
            } else if (box.getSelectedIndex() == 0) {
                warning.setText("Select a workshop.");
            } else if (!btn1.isSelected() && !btn2.isSelected()) {
                warning.setText("Select a session.");
            } else {
                warning.setText(" ");
                String workshopName = box.getSelectedItem().toString().split(":")[0];
                String sessionText = btn1.isSelected() ? "Morning" : "Afternoon";
                String materialsText = c_box.isSelected() ? "Yes" : "No";

                summaryArea.setText(
                        "Name: " + name.getText().trim() + "\n"
                        + "Workshop: " + workshopName + "\n"
                        + "Session: " + sessionText + "\n"
                        + "Materials kit: " + materialsText + "\n"
                        + "Total fee: " + totalFee + " TL"
                );
            }
        });

        clear.addActionListener(e -> {
            name.setText("");
            box.setSelectedIndex(0);
            group.clearSelection();
            c_box.setSelected(false);
            summaryArea.setText("");
            warning.setText(" ");
            totalFee = 0;
            total.setText("Total fee: 0 TL");
        });

    }

}
