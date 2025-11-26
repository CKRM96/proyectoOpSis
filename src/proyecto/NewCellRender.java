
package proyecto;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class NewCellRender extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object obj, boolean isSelected, boolean hasFocus, int row, int col) 
    {
        Component component = super.getTableCellRendererComponent(table, obj, isSelected, hasFocus, row, col);
        Font customFont = new Font("Arial", Font.BOLD, 16);

        if (table.getValueAt(row, 5) != null) {
            component.setForeground(Color.BLACK);
            component.setFont(customFont);
            if ("EJECUCION".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.GREEN);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            if ("BLOQUEADO".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.RED);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            if ("BLOQUEADO SUSPENDIDO".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.orange);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            if ("LISTO SUSPENDIDO".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.cyan);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            if ("LISTO".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.yellow);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            if ("TERMINADO".equals(table.getValueAt(row, 5))) {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.BLACK);
            } else {
                component.setBackground(Color.WHITE);
            }
            
            
            
            
            
            
            
            
        } else {
            component.setBackground(Color.WHITE);
        }

        return component;
    }
}
