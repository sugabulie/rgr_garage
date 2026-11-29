package org.example.view;

import javax.swing.*;

public class MyFrame extends JFrame {
    private MyPanel panel;

    public MyFrame() {
        setTitle("Гараж");
        setSize(640, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public void setPanel(MyPanel panel) {
        this.panel = panel;
        setJMenuBar(panel.getMenuBar());
        add(panel);
        revalidate();
    }
}
