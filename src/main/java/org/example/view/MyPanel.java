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
    private static final Color BG = new Color(255, 255, 255);
    private static final Color OFF_COLOR = new Color(70, 70, 75);
    private static final Color LABEL_COLOR = new Color(45, 45, 50);
    private static final Color MUTED_TEXT = new Color(120, 120, 128);
    private static final Color[] DEVICE_COLORS = {
            new Color(255, 205, 70), new Color(90, 200, 120)
    };

    private final Controller controller;
    @Getter
    private final JMenuBar menuBar;

    private final JToolBar toolBar;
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
        on.addActionListener(e -> run(new ActionOn(controller.getModel())));

        JMenuItem off = new JMenuItem("off");
        off.addActionListener(e -> run(new ActionOff(controller.getModel())));

        JMenuItem sw = new JMenuItem("swich");
        sw.addActionListener(e -> run(new ActionSwitch(controller.getModel())));

        remote.add(on);
        remote.add(off);
        remote.add(sw);
        return remote;
    }

    private JToolBar createToolBar() {
        JToolBar bar = new JToolBar("Пульт управления");
        bar.setFloatable(true);
        bar.setOrientation(JToolBar.VERTICAL);

        onButton = createButton("on", "Включить активное устройство",
                e -> run(new ActionOn(controller.getModel())));
        offButton = createButton("off", "Выключить активное устройство",
                e -> run(new ActionOff(controller.getModel())));
        switchButton = createButton("swich", "Сменить активное устройство (стратегию)",
                e -> run(new ActionSwitch(controller.getModel())));

        bar.add(onButton);
        bar.add(offButton);
        bar.add(switchButton);
        return bar;
    }

    private JButton createButton(String text, String toolTip, ActionListener listener) {
        JButton button = new JButton(text);
        button.setToolTipText(toolTip);
        button.addActionListener(listener);
        return button;
    }

    private void run(Action action) {
        controller.executeCommand(action);
        syncButtons();
        repaint();
    }

    private void syncButtons() {
        Device active = controller.getModel().getActiveDevice();
        boolean isLight = active == controller.getModel().getLight();
        onButton.setFont(onButton.getFont().deriveFont(isLight ? Font.BOLD : Font.PLAIN));
        offButton.setFont(offButton.getFont().deriveFont(!isLight ? Font.BOLD : Font.PLAIN));
        switchButton.setFont(switchButton.getFont().deriveFont(Font.PLAIN));
    }

    private static final int INDICATOR_SIZE = 64;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int left = toolBar.getParent() == this ? toolBar.getWidth() : 0;
            int areaWidth = getWidth() - left;
            int centerY = getHeight() / 2 - 50;

            List<Device> devices = controller.getModel().getDevices();
            Device activeDevice = controller.getModel().getActiveDevice();

            for (int i = 0; i < devices.size(); i++) {
                Device device = devices.get(i);
                int cx = left + areaWidth * (i + 1) / (devices.size() + 1);
                drawIndicator(g2, cx, centerY, device, device == activeDevice, DEVICE_COLORS[i % DEVICE_COLORS.length]);
            }

            if (activeDevice != null) {
                g2.setFont(getFont().deriveFont(Font.PLAIN, 12f));
                g2.setColor(MUTED_TEXT);
                drawCentered(g2, "Текущая цель: " + activeDevice.getName(), left + areaWidth / 2, centerY + INDICATOR_SIZE + 80);
            }
        } finally {
            g2.dispose();
        }
    }
    private void drawIndicator(Graphics2D g, int cx, int y, Device device, boolean selected, Color colorOn) {
        boolean active = device.isActive();
        int d = 64;
        int x = cx - d / 2;

        g.setColor(active ? colorOn : OFF_COLOR);
        g.fillOval(x, y, d, d);

        g.setFont(getFont().deriveFont(selected ? Font.BOLD : Font.PLAIN, 14f));
        g.setColor(LABEL_COLOR);
        drawCentered(g, device.getName(), cx, y + d + 28);

        g.setFont(getFont().deriveFont(13f));
        g.setColor(active ? colorOn.darker() : MUTED_TEXT);
        drawCentered(g, device.getStatusText(), cx, y + d + 48);
    }

    private void drawCentered(Graphics2D g, String s, int cx, int y) {
        g.drawString(s, cx - g.getFontMetrics().stringWidth(s) / 2, y);
    }
}