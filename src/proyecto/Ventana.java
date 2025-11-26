package proyecto;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.SystemColor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Rectangle2D;
import javax.swing.ScrollPaneConstants;

public class Ventana extends JFrame implements Runnable, MouseMotionListener {

    static boolean iniciado = false;
    private JScrollPane scrollPane;
    private JTable tabla;
    ArrayList<ProcesosC2> datos = new ArrayList<ProcesosC2>();
    DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
    JLabel lblHora = new JLabel("00:00:00");
    JButton genTabla, iSimulacion;
    JPanel panMain, pan1,panHora;
    JLabel lblC1,lblC2;
    PanelC2 pan2;
    PanelC4 pnl4;
    LocalTime hSistema;
    Thread hilo;
    DefaultTableModel modelo;
    NewCellRender newCellRender = new NewCellRender();

    
    public Ventana() {
        super("Modelo de los 7 estados");
        hilo = new Thread(this);
        hilo.start();
        alta();
        paneles();
    }

    public void alta() {
        setSize(1600, 1080);
        //this.setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void paneles() {
        panMain = new JPanel(null);
        panMain.setOpaque(true);
        setContentPane(panMain);
        
        
        pan1 = new JPanel();
        pan1.setBounds(0, 0, 960, 540);
        pan1.setBackground(new Color(153,204,255));
        
        panMain.add(pan1);
        pan1.setLayout(null);
        
        lblC1 = new JLabel("C1");
        lblC1.setForeground(new Color(255, 255, 255));
        lblC1.setFont(new Font("TimesNewRoman", Font.BOLD, 18));
        lblC1.setLocation(10, 10);
        lblC1.setSize(97, 14);
        
        lblHora.setForeground(new Color(139, 0, 0));
        lblHora.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblHora.setHorizontalAlignment(SwingConstants.CENTER);
        lblHora.setLocation(800, 250);
        lblHora.setSize(121, 24);
        
        pan1.add(lblC1);
        genTabla = new JButton("Generar Tabla");
        genTabla.setLocation(337, 269);
        genTabla.setSize(121, 20);
        genTabla.setFont(new Font("TimesNewRoman", Font.BOLD, 12));
        iSimulacion = new JButton("Iniciar Simulación");
        iSimulacion.setLocation(484, 269);
        iSimulacion.setSize(150, 20);
        iSimulacion.setEnabled(false);
        iSimulacion.setFont(new Font("TimesNewRoman", Font.BOLD, 12));
        pan1.add(genTabla);
        pan1.add(iSimulacion);
        
        panHora = new JPanel();
        panHora.setBounds(820, 540, 140, 50);
        panHora.setBackground(new Color(255, 255, 255));
        panMain.add(panHora);
        panHora.setLayout(null);
        panHora.add(lblHora);
        scrollPane = new JScrollPane(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBounds(10, 46, 940, 210);
        pan1.add(scrollPane);
        String[] columnName = new String[]{"ID", "HIP", "TTP", "Q", "PRI", "STATUS", "SUC 1", "HI SUC1", "TT SUC1", "SUC2", "HI SUC2", "TT SUC2", "HI BS", "TT BS", "HI LS", "TT LS", "RM"};

        tabla = new JTable();
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        tabla.setModel(new DefaultTableModel(
                new Object[][]{{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},}, columnName) {
            public boolean isCellEditable(int row, int column) {
                return true;
            }
        }
        );
        
        tabla.getColumnModel().getColumn(0).setPreferredWidth(31);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(64);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(35);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(24);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(32);
        tabla.getColumnModel().getColumn(5).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(6).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(7).setPreferredWidth(64);
        tabla.getColumnModel().getColumn(8).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(9).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(10).setPreferredWidth(64);
        tabla.getColumnModel().getColumn(11).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(12).setPreferredWidth(64);
        tabla.getColumnModel().getColumn(13).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(14).setPreferredWidth(64);
        tabla.getColumnModel().getColumn(15).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(16).setPreferredWidth(40);
        scrollPane.setViewportView(tabla);
        tabla.setFillsViewportHeight(true);
        altaAccion(columnName);
        pan2 = new PanelC2(datos);
        Thread updtp2 = new Thread(pan2);
        updtp2.start();
        panMain.add(pan2);
        pnl4 = new PanelC4(pan2);
        pnl4.setBounds(960, 0, 960, 540);
        Thread p4 = new Thread(pnl4);
        p4.start();
        panMain.add(pnl4);
        pnl4.setBackground(new Color(153, 204, 255));
        iSimulacion.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                iniciado = true;
            }
        }
        );
    }

    public void altaAccion(String[] columnas) {

        genTabla.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hSistema = LocalTime.now().plusSeconds(120);
                for (int i = 0, id = 150; i < 10; i++, id += 35) {
                    if (i == 0) {
                        datos.add(new ProcesosC2(id, hSistema));
                    } else {
                        hSistema = hSistema.plusSeconds((int) (Math.random() * 30 + 30));
                        datos.add(new ProcesosC2(id, hSistema));
                    }
                }
                iSimulacion.setEnabled(true);
                genTabla.setEnabled(false);

                Object data[][] = new Object[10][17];
                for (int i = 0; i < 10; i++) {
                    data[i][0] = datos.get(i).getID();
                    data[i][1] = formatoHora.format(datos.get(i).getHorainicioProce());
                    data[i][2] = datos.get(i).getTtp();
                    data[i][3] = datos.get(i).getQ();
                    data[i][4] = datos.get(i).getPri();
                    data[i][5] = datos.get(i).getStatus();
                    data[i][6] = datos.get(i).getSuc1();
                    data[i][7] = formatoHora.format(datos.get(i).getHis1());
                    data[i][8] = datos.get(i).getTtsuc1();
                    data[i][9] = datos.get(i).getSuc2();
                    data[i][10] = formatoHora.format(datos.get(i).getHis2());
                    data[i][11] = datos.get(i).getTtsuc2();
                    data[i][12] = formatoHora.format(datos.get(i).getHibs());
                    data[i][13] = datos.get(i).getTtbs();
                    data[i][14] = formatoHora.format(datos.get(i).getHils());
                    data[i][15] = datos.get(i).getTtls();
                    data[i][16] = datos.get(i).getRamInt();
                }

                modelo = new DefaultTableModel(data, columnas) {
                    boolean uS = false;

                    public boolean isCellEditable(int row, int column) {
                        if (column == 0 || column == 3 || column == 5) {
                            return false;
                        } else {
                            return true;
                        }
                    }

                    public void setValueAt(Object v, int row, int column) { //metodo para cambiar valores y se actuaize auto
                        if (!uS) {
                            new Thread() {
                                public void run() {
                                    uS = true;
                                    while (1 != 0) {
                                        actualizarDatos();
                                    }
                                }
                            }.start();
                        }
                        if (column == 2 || column == 3 || column == 4 || column == 6 || column == 8 || column == 9 || column == 11 || column == 13 || column == 15 || column == 16 || column == 16) {//Columnas de numeros
                            if (isNum(v)) {
                                datos.get(row).actualizarDatos(Integer.parseInt((String) v), column);
                            }
                        }
                        if (column == 1 || column == 7 || column == 10 || column == 12 || column == 14) {//columnas de formato hora
                            if (isTime(v)) {
                                super.setValueAt(v, row, column);
                                datos.get(row).actualizarHora(LocalTime.parse((String) v), column);;
                                if (column == 1) {
                                    hSistema = LocalTime.parse((String) v);
                                    actualizarHorasProcesos(row);
                                }
                            }
                        }

                    }

                    public void actualizarDatos() {
                        for (int i = 0; i < 10; i++) {
                            super.setValueAt(datos.get(i).getID(), i, 0);
                            super.setValueAt(formatoHora.format(datos.get(i).getHorainicioProce()), i, 1);
                            super.setValueAt(datos.get(i).getTtp(), i, 2);
                            super.setValueAt(datos.get(i).getQ(), i, 3);
                            super.setValueAt(datos.get(i).getPri(), i, 4);
                            super.setValueAt(datos.get(i).getStatus(), i, 5);
                            super.setValueAt(datos.get(i).getSuc1(), i, 6);
                            super.setValueAt(formatoHora.format(datos.get(i).getHis1()), i, 7);
                            super.setValueAt(datos.get(i).getTtsuc1(), i, 8);
                            super.setValueAt(datos.get(i).getSuc2(), i, 9);
                            super.setValueAt(formatoHora.format(datos.get(i).getHis2()), i, 10);
                            super.setValueAt(datos.get(i).getTtsuc2(), i, 11);
                            super.setValueAt(formatoHora.format(datos.get(i).getHibs()), i, 12);
                            super.setValueAt(datos.get(i).getTtbs(), i, 13);
                            super.setValueAt(formatoHora.format(datos.get(i).getHils()), i, 14);
                            super.setValueAt(datos.get(i).getTtls(), i, 15);
                            super.setValueAt(datos.get(i).getRamInt(), i, 16);
                        }
                    }
                };

                tabla.setModel(modelo);
                tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
                tabla.getColumnModel().getColumn(1).setPreferredWidth(85);
                tabla.getColumnModel().getColumn(2).setPreferredWidth(45);
                tabla.getColumnModel().getColumn(3).setPreferredWidth(24);
                tabla.getColumnModel().getColumn(4).setPreferredWidth(32);
                tabla.getColumnModel().getColumn(5).setPreferredWidth(130);
                tabla.getColumnModel().getColumn(5).setCellRenderer(newCellRender);
                tabla.getColumnModel().getColumn(6).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(7).setPreferredWidth(85);
                tabla.getColumnModel().getColumn(8).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(9).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(10).setPreferredWidth(85);
                tabla.getColumnModel().getColumn(11).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(12).setPreferredWidth(85);
                tabla.getColumnModel().getColumn(13).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(14).setPreferredWidth(85);
                tabla.getColumnModel().getColumn(15).setPreferredWidth(60);
                tabla.getColumnModel().getColumn(16).setPreferredWidth(50);
                tabla.getModel().setValueAt(datos.get(0).getID(), 0, 0);
                tabla.setFont(new Font("TimesNewRoman", 0, 14));
            }
        });

    }

    private boolean isNum(Object o) {
        if (o == null) {
            return false;
        }
        try {
            Double.parseDouble(String.valueOf(o));
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private boolean isTime(Object s) {
        if (s == null) {
            return false;
        }
        try {
            LocalTime.parse((String) s);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void actualizarHorasProcesos(int posInicio) {
        int lenght = 10 - posInicio;
        for (int i = 0; i < lenght; i++) {
            datos.get(posInicio).actualizarHora(hSistema, 1);;
            posInicio++;
            hSistema = hSistema.plusSeconds((int) (Math.random() * 30 + 30));

        }
    }
    

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        Ventana v = new Ventana();

    }

    @Override
    public void run() {
        while (true) {
            lblHora.setText(formatoHora.format(LocalTime.now()));
            if (lblHora.getText().substring(6).equals("00")) {
                System.gc();
            }

        }

    }

    @Override
    public void mouseDragged(MouseEvent e) {}
    
    public void mouseMoved(MouseEvent ev) {
    Graphics g = getGraphics();
    Graphics2D g2 = (Graphics2D) g;
    g2.setColor(Color.white);
    g2.fill(new Rectangle2D.Double(800, 480, 100, 20));
    g2.setColor(Color.black);
    g2.drawString("X: " + ev.getX() + " Ye:" + ev.getY(), 10, 500);
    }
}






