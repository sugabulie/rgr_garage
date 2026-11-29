package org.example;

import org.example.controller.Controller;
import org.example.model.Garage;
import org.example.view.MyFrame;
import org.example.view.MyPanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Garage model = new Garage();
            Controller controller = new Controller(model);
            MyPanel panel = new MyPanel(controller);

            MyFrame frame = new MyFrame();
            frame.setPanel(panel);
            frame.setVisible(true);
        });
    }
}
