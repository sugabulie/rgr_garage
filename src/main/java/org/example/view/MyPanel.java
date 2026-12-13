package org.example.view;

import lombok.Getter;
import org.example.controller.Controller;
import org.example.controller.action.Action;
import org.example.controller.action.ActionOff;
import org.example.controller.action.ActionOn;
import org.example.controller.action.ActionSwitch;
import org.example.model.Device;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class MyPanel extends JPanel {
    private static final Color BG = new Color(30, 30, 34);
    private static final Color OFF_COLOR = new Color(70, 70, 75);
    private static final Color TITLE_COLOR = new Color(220, 220, 225);
    private static final Color OFF_TEXT = new Color(130, 130, 138);
    /** Цвета индикаторов по порядку устройств в гараже (свет, ворота). */
    private static final Color[] DEVICE_COLORS = {
            new Color(255, 205, 70), new Color(90, 200, 120)
    };

    private final Controller controller;
    @Getter
    private final JMenuBar menuBar;

    private JToolBar toolBar;
    private JButton onButton;
    private JButton offButton;
    private JButton switchButton;

    public MyPanel(Controller controller) {
        this.controller = controller;
        setLayout(new BorderLayout());
        setBackground(BG);

        menuBar = new JMenuBar();
        menuBar.add(getRemote(controller));

        toolBar = createToolBar();
        add(toolBar, BorderLayout.WEST);
    }

    private JMenu getRemote(Controller controller) {
        JMenu remote = new JMenu("Пульт");

        JMenuItem on = new JMenuItem("on");
        on.addActionListener(e -> press(new ActionOn(controller.getModel()), onButton));
        JMenuItem off = new JMenuItem("off");
        off.addActionListener(e -> press(new ActionOff(controller.getModel()), offButton));
        JMenuItem sw = new JMenuItem("swich");
        sw.addActionListener(e -> press(new ActionSwitch(controller.getModel()), switchButton));

        remote.add(on);
        remote.add(off);
        remote.add(sw);
        return remote;
    }

    private JToolBar createToolBar() {
        JToolBar bar = new JToolBar("Пульт управления");
        bar.setFloatable(true);
        bar.setOrientation(JToolBar.VERTICAL);

        onButton = createButton("on", "Включить свет",
                e -> press(new ActionOn(controller.getModel()), onButton));
        offButton = createButton("off", "Выключить свет",
                e -> press(new ActionOff(controller.getModel()), offButton));
        switchButton = createButton("swich", "Открыть / закрыть ворота",
                e -> press(new ActionSwitch(controller.getModel()), switchButton));

        bar.add(onButton);
        bar.add(offButton);
        bar.add(switchButton);
        return bar;
    }

    private JButton createButton(String text, String toolTip, ActionListener action) {
        JButton button = new JButton(text);
        button.setToolTipText(toolTip);
        button.addActionListener(action);
        return button;
    }

    /** Выполняет команду и подсвечивает нажатую кнопку пульта. */
    private void press(Action action, JButton pressed) {
        controller.executeCommand(action);
        repaint();
        for (JButton b : new JButton[]{onButton, offButton, switchButton}) {
            b.setFont(b.getFont().deriveFont(Font.PLAIN));
        }
        pressed.setFont(pressed.getFont().deriveFont(Font.BOLD));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int left = toolBar.getParent() == this ? toolBar.getWidth() : 0;
        int areaWidth = getWidth() - left;
        int centerY = getHeight() / 2 - 50;

        List<Device> devices = controller.getModel().getDevices();
        for (int i = 0; i < devices.size(); i++) {
            int cx = left + areaWidth * (i + 1) / (devices.size() + 1);
            drawIndicator(g2, cx, centerY, devices.get(i), DEVICE_COLORS[i % DEVICE_COLORS.length]);
        }
        g2.dispose();
    }

    private void drawIndicator(Graphics2D g, int cx, int y, Device device, Color colorOn) {
        boolean state = device.isActive();
        int d = 64;
        int x = cx - d / 2;

        if (state) {
            g.setColor(new Color(colorOn.getRed(), colorOn.getGreen(), colorOn.getBlue(), 60));
            g.fillOval(x - 10, y - 10, d + 20, d + 20);
        }
        g.setColor(state ? colorOn : OFF_COLOR);
        g.fillOval(x, y, d, d);

        g.setFont(getFont().deriveFont(Font.BOLD, 14f));
        g.setColor(TITLE_COLOR);
        drawCentered(g, device.getName(), cx, y + d + 28);

        g.setFont(getFont().deriveFont(13f));
        g.setColor(state ? colorOn : OFF_TEXT);
        drawCentered(g, device.getStatusText(), cx, y + d + 48);
    }

    private void drawCentered(Graphics2D g, String s, int cx, int y) {
        g.drawString(s, cx - g.getFontMetrics().stringWidth(s) / 2, y);
    }
}
