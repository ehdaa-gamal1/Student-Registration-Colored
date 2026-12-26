import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class QuizStyle {
    public static final Color BACKGROUND = new Color(239, 246, 252);
    public static final Color NAVY = new Color(32, 65, 105);
    public static void button(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        button.setFont(button.getFont().deriveFont(Font.BOLD, 15f));
        button.setFocusPainted(false);
    }
    public static void table(JTable table) {
        table.setRowHeight(30);
        table.setSelectionBackground(new Color(183, 214, 245));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(207, 220, 232));
        table.setFillsViewportHeight(true);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, selected, focus, row, col);
                if (!selected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(232, 242, 250));
                    c.setForeground(NAVY);
                }
                return c;
            }
        });
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int col) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(t, value, selected, focus, row, col);
                label.setOpaque(true);
                label.setBackground(NAVY);
                label.setForeground(Color.WHITE);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setFont(label.getFont().deriveFont(Font.BOLD, 14f));
                label.setPreferredSize(new Dimension(0, 34));
                return label;
            }
        });
    }
}
