package proyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelC2 extends JPanel implements Runnable {
    Boolean proce1 = false, proce2 = false;
    Image fondoC2 = new ImageIcon(getClass().getResource("/Imagenes/cuadrante2.png")).getImage();
    boolean iniciar = false, borrarProce = false;
    ArrayList<ProcesosC2> procesos;
    LinkedList<ProcesosC2> nuevos = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> listos = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> s20 = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> s30 = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> s40 = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> s50 = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> bloqSusp = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> listoSusp = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> terminado = new LinkedList<ProcesosC2>();
    LinkedList<ProcesosC2> proceso = new LinkedList<ProcesosC2>();
    
    public PanelC2(ArrayList<ProcesosC2> procesos) {
        this.setBounds(0, 330, 960, 540);
        this.procesos = procesos;
    }

    public void proceso() {
        for (int i = 0; i < procesos.size(); i++) {
            procesos.get(i).start();
            nuevos.add(procesos.get(i));
        }
        iniciar = true;
    }

    public void altaProceso() {
        for (int i = 0; i < nuevos.size(); i++) {
            if (nuevos.get(i).getHorainicioProce().isBefore(LocalTime.now())) {
                nuevos.get(i).setStatus("NUEVO");
                nuevos.get(i).setProgreso(1);
                listos.add(nuevos.get(i));
                nuevos.get(i).setStatus("LISTO");
                nuevos.get(i).setProgreso(1);
                nuevos.get(i).ram = true;
                nuevos.remove(i);
            }
        }
        for (int i = 0; i < listos.size(); i++) {

            if (i < listos.size()) {
                if (!listos.get(i).ram) {
                    listoSusp.add(listos.get(i));
                    listos.remove(i);
                }
            }
            if (i < listos.size()) {
                if (listos.get(i).getProgreso() == 1 && listos.get(i).getHis1().isBefore(LocalTime.now())) {
                    listos.get(i).setStatus("BLOQUEADO");
                    listos.get(i).setProgreso(2);
                    if (listos.get(i).suc1 == 20) {
                        s20.add(listos.get(i));
                    }
                    if (listos.get(i).suc1 == 30) {
                        s30.add(listos.get(i));
                    }
                    if (listos.get(i).suc1 == 40) {
                        s40.add(listos.get(i));
                    }
                    if (listos.get(i).suc1 == 50) {
                        s50.add(listos.get(i));
                    }
                    listos.remove(i);
                }
            }
            if (i < listos.size()) {
                if (listos.get(i).getProgreso() == 3 && listos.get(i).getHis2().isBefore(LocalTime.now())) {
                    listos.get(i).setStatus("BLOQUEADO");
                    listos.get(i).ram = true;
                    listos.get(i).setProgreso(4);
                    if (listos.get(i).suc2 == 20) {
                        s20.add(listos.get(i));
                    }
                    if (listos.get(i).suc2 == 30) {
                        s30.add(listos.get(i));
                    }
                    if (listos.get(i).suc2 == 40) {
                        s40.add(listos.get(i));
                    }
                    if (listos.get(i).suc2 == 50) {
                        s50.add(listos.get(i));
                    }
                    listos.remove(i);
                }
            }
            if (i < listos.size()) {
                if (listos.get(i).getProgreso() == 5 && listos.get(i).getHibs().isBefore(LocalTime.now())) {
                    listos.get(i).setStatus("BLOQUEADO SUSPENDIDO");
                    listos.get(i).setProgreso(6);
                    listos.get(i).ram = false;
                    bloqSusp.add(listos.get(i));
                    listos.remove(i);
                }
            }
            if (i < listos.size()) {
                if (listos.get(i).getProgreso() == 7 && listos.get(i).getHils().isBefore(LocalTime.now())) {
                    listos.get(i).setStatus("LISTO SUSPENDIDO");
                    listos.get(i).setProgreso(8);
                    listos.get(i).ram = false;
                    listoSusp.add(listos.get(i));
                    listos.remove(i);
                }
            }
            if (i < listos.size()) {
                if (listos.get(i).getProgreso() == 9 && listos.get(i).ttp <= 0) {
                    listos.get(i).setStatus("TERMINADO");
                    listos.get(i).ram = false;
                    listos.get(i).stop();
                    terminado.add(listos.get(i));
                    listos.remove(i);

                }
            }
            if (i < listos.size()) {
                if (i == 0) {
                    if (!proce1 || !proce2) {
                        if (!proce1) {
                            listos.get(0).setProc(1);
                            proce1 = true;
                        } else {
                            proce2 = true;
                            listos.get(0).setProc(2);
                        }
                        listos.get(0).setStatus("EJECUCION");
                        listos.get(0).ram = true;
                        proceso.add(listos.get(0));
                        listos.remove();
                    }
                }
            }

        }
        for (int i = 0; i < proceso.size(); i++) {
            if (i < proceso.size()) {
                if (proceso.get(i).getProgreso() == 1 && proceso.get(i).getHis1().isBefore(LocalTime.now())) {
                    proceso.get(i).setStatus("BLOQUEADO");
                    proceso.get(i).ram = true;
                    proceso.get(i).setProgreso(2);
                    proceso.get(i).setTq(5);
                    if (proceso.get(i).suc1 == 20) {
                        s20.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc1 == 30) {
                        s30.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc1 == 40) {
                        s40.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc1 == 50) {
                        s50.add(proceso.get(i));
                    }

                    proceso.get(i).settQ(false);
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);
                }
            }
            if (i < proceso.size()) {
                if (proceso.get(i).getProgreso() == 3 && proceso.get(i).getHis2().isBefore(LocalTime.now())) {
                    proceso.get(i).setStatus("BLOQUEADO");
                    proceso.get(i).ram = true;
                    proceso.get(i).setProgreso(4);
                    proceso.get(i).setTq(5);
                    if (proceso.get(i).suc2 == 20) {
                        s20.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc2 == 30) {
                        s30.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc2 == 40) {
                        s40.add(proceso.get(i));
                    }
                    if (proceso.get(i).suc2 == 50) {
                        s50.add(proceso.get(i));
                    }
                    proceso.get(i).settQ(false);
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);
                }
            }
            if (i < proceso.size()) {
                if (proceso.get(i).getProgreso() == 5 && proceso.get(i).getHibs().isBefore(LocalTime.now())) {
                    proceso.get(i).setStatus("BLOQUEADO SUSPENDIDO");
                    proceso.get(i).ram = false;
                    proceso.get(i).setProgreso(6);
                    proceso.get(i).setTq(5);
                    bloqSusp.add(proceso.get(i));
                    proceso.get(i).settQ(false);
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);
                }
            }
            if (i < proceso.size()) {
                if (proceso.get(i).getProgreso() == 7 && proceso.get(i).getHils().isBefore(LocalTime.now())) {
                    proceso.get(i).setStatus("LISTO SUSPENDIDO");
                    proceso.get(i).ram = false;
                    proceso.get(i).setProgreso(8);
                    proceso.get(i).setTq(5);
                    listoSusp.add(proceso.get(i));
                    proceso.get(i).settQ(false);
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);
                }
            }
            if (i < proceso.size()) {
                if (proceso.get(i).getProgreso() == 9 && proceso.get(i).ttp <= 0) {
                    proceso.get(i).setStatus("TERMINADO");
                    proceso.get(i).ram = false;
                    proceso.get(i).setTq(5);
                    //proceso.get(i).stop();
                    terminado.add(proceso.get(i));
                    proceso.get(i).settQ(false);
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);

                }
            }
            if (i < proceso.size()) {
                if (proceso.get(i).quantum()) {
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.get(i).setStatus("LISTO");
                    proceso.get(i).ram = true;
                    proceso.get(i).setTq(5);
                    proceso.get(i).settQ(false);
                    listos.add(proceso.get(i));
                    if (proceso.get(i).getProc() == 1) {
                        proce1 = false;
                    } else {
                        proce2 = false;
                    }
                    proceso.remove(i);
                    borrarProce = true;
                }
            }
        }
        for (int i = 0; i < s20.size(); i++) {
            if (s20.size() > i) {
                if (s20.get(i).getTtsuc1() <= 0 && s20.get(i).getProgreso() == 2) {
                    s20.get(i).setStatus("LISTO");
                    s20.get(i).ram = true;
                    s20.get(i).setProgreso(3);
                    listos.add(s20.get(i));
                    s20.remove(i);
                }
            }
        }
        for (int i = 0; i < s30.size(); i++) {
            if (s30.size() > i) {
                if (s30.get(i).getTtsuc1() <= 0 && s30.get(i).getProgreso() == 2) {
                    s30.get(i).setStatus("LISTO");
                    s30.get(i).ram = true;
                    listos.add(s30.get(i));
                    s30.get(i).setProgreso(3);
                    s30.remove(i);
                }
            }
        }
        for (int i = 0; i < s40.size(); i++) {
            if (s40.size() > i) {
                if (s40.get(i).getTtsuc1() <= 0 && s40.get(i).getProgreso() == 2) {
                    s40.get(i).setStatus("LISTO");
                    s40.get(i).ram = true;
                    listos.add(s40.get(i));
                    s40.get(i).setProgreso(3);
                    s40.remove(i);
                }
            }
        }
        for (int i = 0; i < s50.size(); i++) {
            if (s50.size() > i) {
                if (s50.get(i).getTtsuc1() <= 0 && s50.get(i).getProgreso() == 2) {
                    s50.get(i).setStatus("LISTO");
                    s50.get(i).ram = true;
                    listos.add(s50.get(i));
                    s50.get(i).setProgreso(3);
                    s50.remove(i);
                }
            }
        }
        for (int i = 0; i < s20.size(); i++) {
            if (s20.size() > i) {
                if (s20.get(i).getTtsuc2() <= 0 && s20.get(i).getProgreso() == 4) {
                    s20.get(i).setStatus("LISTO");
                    s20.get(i).ram = true;
                    listos.add(s20.get(i));
                    s20.get(i).setProgreso(5);
                    s20.remove(i);
                }
            }
        }
        for (int i = 0; i < s30.size(); i++) {
            if (s30.size() > i) {
                if (s30.get(i).getTtsuc2() <= 0 && s30.get(i).getProgreso() == 4) {
                    s30.get(i).setStatus("LISTO");
                    s30.get(i).ram = true;
                    listos.add(s30.get(i));
                    s30.get(i).setProgreso(5);
                    s30.remove(i);
                }
            }
        }
        for (int i = 0; i < s40.size(); i++) {
            if (s40.size() > i) {
                if (s40.get(i).getTtsuc2() <= 0 && s40.get(i).getProgreso() == 4) {
                    s40.get(i).setStatus("LISTO");
                    s40.get(i).ram = true;
                    listos.add(s40.get(i));
                    s40.get(i).setProgreso(5);
                    s40.remove(i);
                }
            }
        }
        for (int i = 0; i < s50.size(); i++) {
            if (s50.size() > i) {
                if (s50.get(i).getTtsuc2() <= 0 && s50.get(i).getProgreso() == 4) {
                    s50.get(i).setStatus("LISTO");
                    s50.get(i).ram = true;
                    listos.add(s50.get(i));
                    s50.get(i).setProgreso(5);
                    s50.remove();
                }
            }
        }
        for (int i = 0; i < bloqSusp.size(); i++) {
            if (bloqSusp.size() > i) {
                if (bloqSusp.get(i).getTtbs() <= 0 && bloqSusp.get(i).getProgreso() == 6) {
                    bloqSusp.get(i).setStatus("LISTO");
                    bloqSusp.get(i).ram = true;
                    listos.add(bloqSusp.get(i));
                    bloqSusp.get(i).setProgreso(7);
                    bloqSusp.remove(i);
                }
            }
        }
        for (int i = 0; i < listoSusp.size(); i++) {
            if (listoSusp.size() > i) {
                if (listoSusp.get(i).getTtls() <= 0 && listoSusp.get(i).getProgreso() == 8) {
                    listoSusp.get(i).setStatus("LISTO");
                    listoSusp.get(i).ram = true;
                    listos.add(listoSusp.get(i));
                    listoSusp.get(i).setProgreso(9);
                    listoSusp.remove(i);
                }
            }
            if (listoSusp.size() > i) {
                if (listoSusp.get(i).getProgreso() != 8 && listoSusp.get(i).ram) {
                    listoSusp.get(i).setStatus("LISTO");
                    listos.add(listoSusp.get(i));
                    listoSusp.remove(i);
                }
            }

        }
        for (int i = 0; i < terminado.size(); i++) {
            terminado.get(i).ram = false;
        }
    }

    public void primero() {
        for (int i = 0; i < listos.size(); i++) {
            if (i == 0) {
                listos.get(i).setPrimero(true);
            } else {
                listos.get(i).setPrimero(false);
            }
        }

        for (int i = 0; i < listoSusp.size(); i++) {
            if (i == 0) {
                listoSusp.get(i).setPrimero(true);
            } else {
                listoSusp.get(i).setPrimero(false);
            }
        }
    }
    
    public void organizar() {
        Collections.sort(listos);
    }

    public void repintar() {
        this.repaint();
        System.out.println("si pinta, algo bien");
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(fondoC2, 0, 0, null);
        //C2
        Graphics2D g2d = (Graphics2D) g;
        Font font = new Font("Phosphate", Font.BOLD, 20);
        FontRenderContext frc = g2d.getFontRenderContext();
        GlyphVector gv = font.createGlyphVector(frc, "C2");
        Shape glifo = gv.getOutline(10, 24);
        //g2d.fill(glifo);
        
        if (listos.size() > 0) {//pintar listos
            for (int i = 0; i < listos.size(); i++) {
                g.setColor(Color.yellow);
                g.fillRect(600 - 24 * i, 47, 23, 24);
                g.setColor(Color.black);
                if (i < listos.size())
					try {
                    g.drawString(listos.get(i).getID() + "", 600 - 24 * i, 68);
                } catch (Exception e) {
                    System.out.println("Da error arturo tonto");
                }
            }
        }
        if (proceso.size() > 0) {//pintar en proceso
            for (int i = 0; i < proceso.size(); i++) {
                g.setColor(Color.green);
                g.fillRect(792, (proceso.get(i).getProc() == 1) ? 48 : 145, 23, 23);
                g.setColor(Color.black);
                if (i < proceso.size()) {
                    g.drawString(proceso.get(i).getID() + "", 792, (proceso.get(i).getProc() == 1) ? 68 : 165);
                }
            }
        }
        if (s20.size() > 0) {//pintar s20
            for (int i = 0; i < s20.size(); i++) {
                g.setColor(Color.red);
                g.fillRect(383 + 24 * i, 119, 24, 24);
                g.setColor(Color.black);
                if (i < s20.size()) {
                    g.drawString(s20.get(i).getID() + "", 383 + 24 * i, 139);
                }
            }
        }
        if (s30.size() > 0) {//pintar s30
            for (int i = 0; i < s30.size(); i++) {
                g.setColor(Color.red);
                g.fillRect(383 + 24 * i, 191, 24, 24);
                g.setColor(Color.black);
                if (i < s30.size()) {
                    g.drawString(s30.get(i).getID() + "", 383 + 24 * i, 211);
                }
            }
        }
        if (s40.size() > 0) {//pintar s40
            for (int i = 0; i < s40.size(); i++) {
                g.setColor(Color.red);
                g.fillRect(383 + 24 * i, 265, 24, 24);
                g.setColor(Color.black);
                if (i < s40.size()) {
                    g.drawString(s40.get(i).getID() + "", 383 + 24 * i, 285);
                }
            }
        }
        if (s50.size() > 0) {//pintar s50
            for (int i = 0; i < s50.size(); i++) {
                g.setColor(Color.red);
                g.fillRect(383 + 24 * i, 335, 24, 24);
                g.setColor(Color.black);
                if (i < s50.size()) {
                    g.drawString(s50.get(i).getID() + "", 383 + 24 * i, 355);
                }
            }
        }
        if (bloqSusp.size() > 0) {//pintar bloqueado suspendido
            for (int i = 0; i < bloqSusp.size(); i++) {
                g.setColor(Color.orange);
                g.fillRect(383 + 24 * i, 383, 24, 24);
                g.setColor(Color.black);
                if (i < bloqSusp.size()) {
                    g.drawString(bloqSusp.get(i).getID() + "", 383 + 24 * i, 403);
                }
            }
        }
        if (listoSusp.size() > 0) {//pintar listo suspendido
            for (int i = 0; i < listoSusp.size(); i++) {
                g.setColor(Color.cyan);
                g.fillRect(383 + 24 * i, 431, 24, 24);
                g.setColor(Color.black);
                if (i < listoSusp.size()) {
                    g.drawString(listoSusp.get(i).getID() + "", 383 + 24 * i, 451);
                }
            }
        }
        if (terminado.size() > 0) {//pintar terminado
            for (int i = 0; i < terminado.size(); i++) {
                g.setColor(Color.white);
                g.fillRect(25 + 24 * i, 409, 24, 24);
                g.setColor(Color.black);
                if (i < terminado.size()) {
                    g.drawString(terminado.get(i).getID() + "", 25 + 24 * i, 429);
                }
            }
        }
    }
    
    public void run() {
        ActualizarC2 actC2 = new ActualizarC2(this);
        actC2.start();
        while (true) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (Ventana.iniciado) {
                if (procesos.size() == 10 && !iniciar) {
                    proceso();
                }
                if (iniciar) {
                    organizar();
                    primero();
                    altaProceso();
                }
            }
            repaint();
        }
    }

}
