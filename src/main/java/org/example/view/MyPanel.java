package org.example.view;

import lombok.Getter;
import org.example.controller.Controller;
import org.example.controller.action.Action;
import org.example.controller.action.ActionOff;
import org.example.controller.action.ActionOn;
import org.example.controller.action.ActionSwitch;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Supplier;

public class MyPanel extends JPanel {
    private static final Color NEUTRAL_COLOR = Color.BLACK;
    private static final Color LIGHT_COLOR = Color.YELLOW;
    private static final Color GATE_COLOR = Color.GREEN;
    private static final int DIAMETER = 64;

    private final Controller controller;
    @Getter
    private final JMenuBar menuBar = new JMenuBar();

    private final JToolBar toolBar = new JToolBar("Пульт управления", JToolBar.VERTICAL);
    private final JButton onButton;
    private final JButton offButton;
    private final JButton switchButton;
    private final List<JButton> buttons;

    public MyPanel(Controller controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        onButton = createButton("on", "Открыть ворота, включить свет", () -> new ActionOn(controller.getModel()));
        offButton = createButton("off", "Закрыть ворота, выключить свет", () -> new ActionOff(controller.getModel()));
        switchButton = createButton("switch", "Переключить состояние", () -> new ActionSwitch(controller.getModel()));
        buttons = List.of(onButton, offButton, switchButton);

        buttons.forEach(toolBar::add);
        add(toolBar, BorderLayout.WEST);

        JMenu remote = new JMenu("Пульт");
        buttons.forEach(b -> {
            JMenuItem item = new JMenuItem(b.getText());
            item.addActionListener(e -> b.doClick());
            remote.add(item);
        });
        menuBar.add(remote);
    }

    private JButton createButton(String text, String toolTip, Supplier<Action> actionSupplier) {
        JButton button = new JButton(text);
        button.setToolTipText(toolTip);
        button.addActionListener(e -> press(actionSupplier.get(), button));
        return button;
    }

    private void press(Action action, JButton pressed) {
        controller.executeCommand(action);
        repaint();
        buttons.forEach(b -> b.setFont(b.getFont().deriveFont(Font.PLAIN)));
        pressed.setFont(pressed.getFont().deriveFont(Font.BOLD));
    }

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

            drawIndicator(g2, left + areaWidth / 3, centerY, "Свет", "горит", "выключен",
                    controller.getModel().getLight().isOn(), LIGHT_COLOR);
            drawIndicator(g2, left + areaWidth * 2 / 3, centerY, "Ворота", "открыты", "закрыты",
                    controller.getModel().getGate().isOpen(), GATE_COLOR);
        } finally {
            g2.dispose();
        }
    }

    private void drawIndicator(Graphics2D g, int cx, int y, String title,
                               String textOn, String textOff, boolean state, Color colorOn) {
        g.setColor(state ? colorOn : NEUTRAL_COLOR);
        g.fillOval(cx - DIAMETER / 2, y, DIAMETER, DIAMETER);

        g.setFont(getFont().deriveFont(Font.BOLD, 14f));
        g.setColor(NEUTRAL_COLOR);
        drawCentered(g, title, cx, y + DIAMETER + 28);

        g.setFont(getFont().deriveFont(13f));
        g.setColor(state ? colorOn : NEUTRAL_COLOR);
        drawCentered(g, state ? textOn : textOff, cx, y + DIAMETER + 48);
    }

    private void drawCentered(Graphics2D g, String s, int cx, int y) {
        g.drawString(s, cx - g.getFontMetrics().stringWidth(s) / 2, y);
    }
}