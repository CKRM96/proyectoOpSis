package proyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Collections;
import java.util.LinkedList;
import javax.swing.ImageIcon;

import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelC4 extends JPanel implements MouseListener, Runnable {
    //ArrayList<Proceso> procesos;
    //LinkedList<Proceso> nuevos, listos, suceso20, suceso30, suceso40, suceso50, bloqueadoSus, listoSus, terminado, procesadores;

    PanelC2 p2;
    LinkedList<Nodo> listaNodos = new LinkedList<Nodo>();
    LinkedList<Ubicacion> localidades = new LinkedList<Ubicacion>();
    LinkedList<Ubicacion> localidadesMV = new LinkedList<Ubicacion>();
    //LinkedList<Proceso> virtual=new LinkedList<Proceso>();
    Nodo aux;
    private ImageIcon gifIcon;

    public PanelC4(PanelC2 p2) {
        this.setBounds(960, 540, 960, 540);
        this.p2 = p2;
        this.setBackground(SystemColor.activeCaption);
        this.addMouseListener(this);
        iniciarLocalidades();
    }

    public void iniciarLocalidades() {
        int x = 20, y = 200, cont = 0;
        for (int i = 0; i < 8; i++) {

            for (int j = 0; j < 8; j++) {
                localidades.add(new Ubicacion(x, y, cont, null));
                //System.out.println("No. "+(cont+1)+" - X:"+x+", Y:"+y+" a�adidos");
                if (x == 181) {
                    x = 20;

                } else {
                    x += 23;
                }
                cont++;
            }
            y += 24;
        }
        listaNodos.add(new Nodo(0, 64));//Primer nodo "hueco" que inicia en la localidad 0, de tama�o 64 //Tiene ant y sig = null
        x = 440;
        y = 140;
        cont = 0;
        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 20; j++) {
                localidadesMV.add(new Ubicacion(x, y, cont, null));
                //System.out.println("No. "+(cont+1)+" - X:"+x+", Y:"+y+" a�adidos");
                if (x >= 870) {
                    x = 440;

                } else {
                    x += 23;
                }
                cont++;
            }
            y += 24;
        }
    }

    public void verificarProcesos() {
        actualizarVirtual();
        if (0 < p2.listoSusp.size()) {
            if (validarNodos(p2.listoSusp.get(0)) && p2.listoSusp.get(0).progreso != 8) {
                if (p2.listoSusp.size() > 0)
					try {
                    p2.listoSusp.get(0).ram = true;
                } catch (Exception e) {
                }
            }
        }
        for (int i = 0; i < p2.procesos.size(); i++) {
            VerificarTerminados();
            VerificarHuecos();
            if (!p2.procesos.get(i).ter) {
                if (p2.procesos.get(i).ram && !p2.procesos.get(i).ter) {//Si el proceso est� en la RAM
                    //System.out.println("ram "+i);
                    if (!tieneNodo(p2.procesos.get(i))) {//Si el proceso no tiene nodo, osea si va iniciando o est� volviendo de la virtual
                        //System.out.println("ram "+i);
                        if (validarNodos(p2.procesos.get(i))) {//Validar que haya hueco disponible en RAM.
                            int ind = getHuecoIndex(p2.procesos.get(i).localidades);
                            if (p2.procesos.get(i).localidades == listaNodos.get(ind).tamaño) {//Si el proceso cabe perfecto
                                listaNodos.get(ind).idP = p2.procesos.get(i).ID;

                                actualizarUbicaciones(listaNodos.get(ind).inicio, listaNodos.get(ind).tamaño, 1, p2.procesos.get(i));

                            } else {//El hueco es mayor que lo requerido por el proceso

                                if (listaNodos.get(ind).sig == null) {//Si el hueco es �ltimo
                                    System.out.println(i);
                                    listaNodos.get(ind).idP = p2.procesos.get(i).getID();
                                    int inicioNvo = listaNodos.get(ind).inicio + p2.procesos.get(i).localidades;
                                    int tamañoNvo = listaNodos.get(ind).tamaño - p2.procesos.get(i).localidades;
                                    Nodo nvo = new Nodo(inicioNvo, tamañoNvo);
                                    listaNodos.get(ind).tamaño = p2.procesos.get(i).localidades;
                                    listaNodos.get(ind).sig = nvo;

                                    actualizarUbicaciones(listaNodos.get(ind).inicio, listaNodos.get(ind).tamaño, 1, p2.procesos.get(i));

                                    nvo.ant = listaNodos.get(ind);
                                    listaNodos.add(nvo);
                                    ordenarNodos();
                                } else {//Si es intermedio o el primero
                                    /*if (listaNodos.get(ind).ant==null) {
									listaNodos.add(0,new Nodo(0,p2.procesos.get(i).localidades));
									listaNodos.get(ind).ant=listaNodos.get(0);
									listaNodos.get(0).sig=listaNodos.get(ind);
									listaNodos.get(ind).inicio=listaNodos.get(0).tama�o;
									listaNodos.get(ind).tama�o=listaNodos.get(ind).inicio-listaNodos.get(ind+1).inicio;
									System.out.println("prim "+listaNodos.get(ind).inicio+" - "+listaNodos.get(ind+1).inicio+": "+(listaNodos.get(ind).inicio-listaNodos.get(ind+1).inicio));
								}
								else {
									listaNodos.add(ind-1,new Nodo(listaNodos.get(ind).inicio,p2.procesos.get(i).localidades));
									listaNodos.get(ind).ant=listaNodos.get(ind-1);
									listaNodos.get(ind-1).sig=listaNodos.get(ind);
									listaNodos.get(ind).inicio=listaNodos.get(ind-1).tama�o;
									listaNodos.get(ind).tama�o=listaNodos.get(ind+1).inicio-listaNodos.get(ind).inicio;
									System.out.println(listaNodos.get(ind+1).inicio+" - "+listaNodos.get(ind).inicio+": "+(listaNodos.get(ind+1).inicio-listaNodos.get(ind).inicio));
								}*/
                                    listaNodos.get(ind).idP = p2.procesos.get(i).getID();
                                    int inicioNvo = listaNodos.get(ind).inicio + p2.procesos.get(i).localidades;
                                    int tamañoNvo = listaNodos.get(ind).tamaño - p2.procesos.get(i).localidades;
                                    System.out.println(inicioNvo + " = " + listaNodos.get(ind).inicio + "+" + listaNodos.get(ind).tamaño + "   id:" + p2.procesos.get(i).ID);
                                    aux = new Nodo(-1, -1, -1);
                                    aux.sig = listaNodos.get(ind).sig;
                                    listaNodos.get(ind).tamaño = p2.procesos.get(i).localidades;

                                    actualizarUbicaciones(listaNodos.get(ind).inicio, listaNodos.get(ind).tamaño, 1, p2.procesos.get(i));

                                    Nodo nvo = new Nodo(inicioNvo, tamañoNvo);
                                    nvo.ant = listaNodos.get(ind);
                                    listaNodos.get(ind).sig = nvo;
                                    nvo.sig = aux.sig;
                                    aux.sig.ant = nvo;
                                    listaNodos.add(ind + 1, nvo);
                                    //ordenarNodos();
                                }
                            }

                        } else {//Si no hay huecos, mandarlo a la virtual
                            System.out.println("HOLA " + i);
                            String statusAnt = p2.procesos.get(i).getStatus();
                            p2.procesos.get(i).ram = false;
                            p2.procesos.get(i).setStatus("LISTO SUSPENDIDO");
                            for (i = 0; i < p2.listos.size(); i++) {
                                //if(p2.listos.get(i).ram)
                            }
                            //virtual.add(p2.procesos.get(i));

                        }
                    }
                } else {//Si no est� en la RAM, hay que verificar que haya sido creado
                    //System.out.println("no est� unu");
                    if (p2.procesos.get(i).getStatus() != "") { //Si ha sido creado
                        if (tieneNodo(p2.procesos.get(i))) {//Si no est� en la RAM y tiene nodo hay que moverlo a la lista virtual
                            //virtual.add(p2.procesos.get(i)); //Y el nodo hay que hacerlo hueco, y si hay un hueco enseguida unirlo
                            actualizarVirtual();
                            p2.procesos.get(i).ram = false;
                            for (int j = 0; j < listaNodos.size(); j++) {
                                if (j < listaNodos.size()) {
                                    if (listaNodos.get(j).idP == p2.procesos.get(i).getID()) { //ubicar el nodo correspondiente al Proceso

                                        if (listaNodos.get(j).sig == null || listaNodos.get(j).ant == null) {//Si es nodo de orilla
                                            if (listaNodos.get(j).sig == null && listaNodos.get(j).ant != null) {//�ltimo nodo
                                                if (listaNodos.get(j).ant.idP == 0) {//Si el nodo anterior es hueco
                                                    aux = new Nodo(-1, -1, -1);
                                                    aux.sig = listaNodos.get(j).ant;
                                                    listaNodos.get(j).inicio = aux.sig.inicio;
                                                    listaNodos.get(j).tamaño = listaNodos.get(j).tamaño + aux.sig.tamaño;
                                                    aux.sig.ant.sig = listaNodos.get(j);
                                                    listaNodos.get(j).ant = aux.sig.ant;
                                                    listaNodos.remove(aux.sig);
                                                    if (j > listaNodos.size()) {
                                                        listaNodos.get(j).idP = 0;
                                                    }
                                                    if (j > listaNodos.size()) {
                                                        actualizarUbicaciones(listaNodos.get(j).inicio, listaNodos.get(j).tamaño, 2, null);
                                                    }

                                                } else {
                                                    listaNodos.get(j).idP = 0; //Hacer hueco el nodo
                                                    actualizarUbicaciones(listaNodos.get(j).inicio, listaNodos.get(j).tamaño, 2, null);

                                                }
                                            }
                                            if (j < listaNodos.size()) {
                                                if (listaNodos.get(j).ant == null && listaNodos.get(j).sig != null) {//Primer nodo

                                                    if (listaNodos.get(j).sig.idP == 0) {//Si el siguiente es hueco
                                                        if (listaNodos.size() > 2) {
                                                            aux = new Nodo(-1, -1, -1);
                                                            aux.sig = listaNodos.get(j).sig;
                                                            aux.sig.sig.ant = listaNodos.get(j);
                                                            listaNodos.get(j).tamaño = listaNodos.get(j).tamaño + aux.sig.tamaño;
                                                            listaNodos.get(j).sig = aux.sig.sig;
                                                            listaNodos.remove(aux.sig);
                                                            listaNodos.get(j).idP = 0;
                                                            actualizarUbicaciones(listaNodos.get(j).inicio, listaNodos.get(j).tamaño, 2, null);

                                                        } else {//Si hay solo 2 nodos, se har� un solo hueco
                                                            listaNodos.get(j).tamaño += listaNodos.get(j).sig.tamaño;
                                                            listaNodos.get(j).idP = 0;
                                                            listaNodos.remove(j + 1);
                                                            actualizarUbicaciones(listaNodos.get(j).inicio, listaNodos.get(j).tamaño, 2, null);
                                                        }

                                                    } else {
                                                        System.out.println(p2.procesos.get(i).ID + "  A la memoria virtual" + p2.procesos.get(i).ram + "   primer nodo");
                                                        //listaNodos.set(j,new Nodo(listaNodos.get(j).inicio, listaNodos.get(j).tama�o));
                                                        aux = new Nodo(listaNodos.get(j).inicio, listaNodos.get(j).tamaño);
                                                        aux.sig = listaNodos.get(j).sig;
                                                        listaNodos.set(j, aux);
                                                    }
                                                }
                                            }
                                        } else {
                                            //Si es un nodo intermedio
                                            if (j < listaNodos.size()) {
                                                if (listaNodos.get(j).ant.idP != 0 && listaNodos.get(j).sig.idP != 0) { //Si ambos nodos vecinos no son huecos
                                                    //System.out.println("Nodo del medio vecinos no huecos "+listaNodos.get(j).idP);
                                                    aux = new Nodo(listaNodos.get(j).inicio, listaNodos.get(j).tamaño);
                                                    aux.sig = listaNodos.get(j).sig;
                                                    aux.ant = listaNodos.get(j).ant;
                                                    listaNodos.get(j).sig.ant = aux;
                                                    listaNodos.get(j).ant.sig = aux;
                                                    listaNodos.set(j, aux);
                                                    if (p2.procesos.get(i).ram) {
                                                        System.out.println("Nodo del medio vecinos huecos " + listaNodos.get(j).idP);
                                                    }
                                                    //actualizarUbicaciones(listaNodos.get(j).inicio, listaNodos.get(j).tama�o, 2, null);

                                                }
                                            }
                                            if (listaNodos.get(j).ant.idP == 0 && listaNodos.get(j).sig.idP != 0) {//Nodo anterior hueco
                                                listaNodos.get(j).ant.sig = listaNodos.get(j).sig;
                                                listaNodos.get(j).sig.ant = listaNodos.get(j).ant;
                                                listaNodos.get(j).ant.tamaño += listaNodos.get(j).tamaño;
                                                if (p2.procesos.get(i).ram) {
                                                    System.out.println("Nodo del medio anterior hueco " + listaNodos.get(j).idP);
                                                }
                                                //actualizarUbicaciones(listaNodos.get(j).ant.inicio,listaNodos.get(j).ant.tama�o, 2, null);

                                                listaNodos.remove(listaNodos.get(j));
                                                ordenarNodos();
                                            }
                                            if (j < listaNodos.size()) {
                                                if (listaNodos.get(j).ant.idP != 0 && listaNodos.get(j).sig.idP == 0) {//Nodo siguiente hueco
                                                    listaNodos.get(j).sig.inicio = listaNodos.get(j).inicio;
                                                    listaNodos.get(j).sig.tamaño += listaNodos.get(j).tamaño;
                                                    listaNodos.get(j).ant.sig = listaNodos.get(j).sig;
                                                    listaNodos.get(j).sig.ant = listaNodos.get(j).ant;
                                                    if (p2.procesos.get(i).ram) {
                                                        System.out.println("Nodo del medio siguiente hueco " + listaNodos.get(j).idP);
                                                    }
                                                    //actualizarUbicaciones(listaNodos.get(j).sig.inicio,listaNodos.get(j).sig.tama�o, 2, null);

                                                    listaNodos.remove(j);
                                                    //ordenarNodos();

                                                }
                                            }
                                            if (j < listaNodos.size()) {
                                                if (listaNodos.get(j).sig != null) {
                                                    if (listaNodos.get(j).ant.idP != 0 && listaNodos.get(j).sig.idP == 0) {//Ambos nodos vecinos son huecos
                                                        if (listaNodos.get(j).ant.ant == null) { //su nodo anterior es el primero
                                                            listaNodos.get(j).sig.inicio = listaNodos.get(j).ant.inicio;
                                                            listaNodos.get(j).sig.tamaño += listaNodos.get(j).tamaño;
                                                            listaNodos.get(j).sig.tamaño += listaNodos.get(j).ant.tamaño;
                                                            System.out.println("Nodo del medio anterior primero " + listaNodos.get(j).idP);
                                                            actualizarUbicaciones(listaNodos.get(j).sig.inicio, listaNodos.get(j).sig.tamaño, 2, null);

                                                            listaNodos.remove(listaNodos.get(j).ant);
                                                            listaNodos.remove(listaNodos.get(j));
                                                            ordenarNodos();
                                                        } else {
                                                            listaNodos.get(j).sig.inicio = listaNodos.get(j).ant.inicio;
                                                            listaNodos.get(j).sig.tamaño += listaNodos.get(j).tamaño;
                                                            listaNodos.get(j).sig.tamaño += listaNodos.get(j).ant.tamaño;
                                                            listaNodos.get(j).ant.ant.sig = listaNodos.get(j).sig;
                                                            listaNodos.get(j).sig.ant = listaNodos.get(j).ant.ant;
                                                            System.out.println("Nodo del medio vecinos huecos " + listaNodos.get(j).idP);

                                                            actualizarUbicaciones(listaNodos.get(j).sig.inicio, listaNodos.get(j).sig.tamaño, 2, null);

                                                            listaNodos.remove(listaNodos.get(j).ant);
                                                            listaNodos.remove(listaNodos.get(j));
                                                            ordenarNodos();
                                                        }
                                                    }
                                                }
                                            }

                                        }
                                    }
                                }
                            }
                        } else { //si no esta en la RAM  pero ya fue creado y no tiene nodo
                            if (p2.procesos.get(i).getTtbs() <= 0 && p2.procesos.get(i).getTtls() <= 0 && !p2.procesos.get(i).isAlive()) {
                                if (validarNodos(p2.procesos.get(i))) {
                                    p2.procesos.get(i).ram = true;
                                    //virtual.remove(p2.procesos.get(i));
                                    //actualizarVirtual();
                                }
                            }
                        }
                        if (p2.procesos.get(i).ter) {
                            p2.procesos.get(i).ult = true;
                        }
                        if (!p2.procesos.get(i).isAlive()) {
                            p2.procesos.get(i).ter = true;
                            //System.out.println("Termina  "+p2.procesos.get(i).ID);
                        }

                    }
                }
            }
        }
    }

    public void VerificarTerminados() {
        for (int i = 0; i < p2.procesos.size(); i++) {
            for (int j = 0; j < listaNodos.size(); j++) {
                if (p2.procesos.get(i).ID == listaNodos.get(j).idP && !p2.procesos.get(i).isAlive()) {
                    listaNodos.get(j).idP = 0;
                }
            }
        }
    }

    public void VerificarHuecos() {
        for (int i = 0; i < listaNodos.size() - 1; i++) {
            if (listaNodos.get(i).idP == 0 && listaNodos.get(i + 1).idP == 0) {
                listaNodos.get(i).tamaño += listaNodos.get(i + 1).tamaño;
                if (listaNodos.get(i + 1).sig != null) {
                    listaNodos.get(i).sig = listaNodos.get(i + 1).sig;
                    listaNodos.get(i + 1).sig.ant = listaNodos.get(i);
                }
                listaNodos.remove(i + 1);
            }
        }
    }

    public boolean tieneNodo(ProcesosC2 p) { //True si el proceso tiene nodo creado
        boolean x = false;
        for (int i = 0; i < listaNodos.size(); i++) {
            if (listaNodos.get(i).idP == p.getID()) {
                x = true;
            }
        }
        return x;
    }

    public boolean validarNodos(ProcesosC2 p) {
        boolean x = false;
        for (int i = 0; i < listaNodos.size(); i++) {
            if (listaNodos.get(i).idP == 0) {
                if (listaNodos.get(i).tamaño >= p.localidades) {
                    x = true;
                }
            }
        }
        return x;
    }

    public int getHuecoIndex(int localidades) {
        for (int i = 0; i < listaNodos.size(); i++) {
            if (listaNodos.get(i).tamaño >= localidades && listaNodos.get(i).idP == 0) {
                //return listaNodos.get(i).inicio;
                return i;
            }
        }
        return -1;
    }

    public void actualizarUbicaciones(int inicio, int tam, int tipo, ProcesosC2 p) {
        for (int i = inicio; i < (i + tam); i++) {
            if (i < 64) {
                if (tipo == 1) { //Asignar procesos a las ubicaciones
                    localidades.get(i).p = p;
                    localidades.get(i).disponible = false;
                }
                if (tipo == 2) { //Desasignar procesos a las ubicaciones
                    localidades.get(i).p = null;
                    localidades.get(i).disponible = true;
                }
            }
        }
    }

    public void ordenarNodos() {
        if (listaNodos.size() > 1) {
            Collections.sort(listaNodos);
        }
    }

    public void actualizarVirtual() {
        for (int i = 0; i < p2.procesos.size(); i++) {
            if (!p2.procesos.get(i).ram && p2.procesos.get(i).getStatus() != "") {//si el proceso no est� en Ram y ya fue creado
                //virtual.add(p2.procesos.get(i));
            }
        }
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setFont(new Font("TimesNewRoman", Font.BOLD, 24));
        g.drawString("RAM", 75, 180);
        g.drawString("Memoria virtual", 530, 130);
////        g.drawString("_____________________________________________________________________________________", 0, 30);

        g.setColor(Color.white);
        g.fillRect(20, 200, 184, 192);
        g.setColor(Color.black);
        for (int i = 0, x = 20, y = 200; i < 9; i++) {
            //System.out.print("X: "+x+", ");
            g.drawLine(x, y, x, y + 192);
            x += 23;
        }
        //System.out.println();
        for (int i = 0, x = 20, y = 200; i < 9; i++) {
            //System.out.print("Y: "+y+", ");
            g.drawLine(x, y, x + 184, y);
            y += 24;
        }

        //g.fillRect(20, 200, 23, 24);
        g.setFont(new Font("TimesNewRoman", Font.BOLD, 12));
        for (int i = 0; i < 64; i++) {

            g.setColor(Color.black);
            g.fillRect(localidades.get(i).x, localidades.get(i).y, 23, 24);
            g.setColor(Color.black);
            g.drawRect(localidades.get(i).x, localidades.get(i).y, 23, 24);
            g.setColor(Color.blue);

        }
        g.setColor(Color.white);
        for (int j = 0; j < listaNodos.size(); j++) {
            for (int j2 = listaNodos.get(j).inicio; j2 < listaNodos.get(j).inicio + listaNodos.get(j).tamaño; j2++) {
                if (j2 < localidades.size()) {
                    g.drawString((listaNodos.get(j).idP == 0) ? "H" : listaNodos.get(j).idP + "", localidades.get(j2).x + 5, localidades.get(j2).y + 15);
                }
            }

        }
        for (int i = 0; i < localidadesMV.size(); i++) {
            g.setColor(Color.black);
            g.fillRect(localidadesMV.get(i).x, localidadesMV.get(i).y, 23, 24);
            g.setColor(Color.black);
            g.drawRect(localidadesMV.get(i).x, localidadesMV.get(i).y, 23, 24);
            g.setColor(Color.white);
        }
        int cMV = 0;
        for (int i = 0; i < p2.procesos.size(); i++) {
            for (int j = cMV; j < cMV + p2.procesos.get(i).localidades; j++) {
                if (!p2.procesos.get(i).ram && !p2.procesos.get(i).ter && (p2.procesos.get(i).status == "LISTO SUSPENDIDO" || p2.procesos.get(i).status == "BLOQUEADO SUSPENDIDO")) {
                    g.drawString(p2.procesos.get(i).ID + "", localidadesMV.get(j).x + 5, localidadesMV.get(j).y + 15);
                }
            }
            cMV += p2.procesos.get(i).localidades;
        }
        g.setFont(new Font("Arial", Font.BOLD, 16));
        //g.drawString("150", 20, 217);
        g.setColor(Color.black);
        for (int i = 0; i < listaNodos.size(); i++) {
//            g.drawString((listaNodos.get(i).idP == 0) ? " |" + "H" + " | " + listaNodos.get(i).inicio + " | " + listaNodos.get(i).tamaño + "| -->" : " |" + listaNodos.get(i).idP + "" + " | " + listaNodos.get(i).inicio + " | " + listaNodos.get(i).tamaño + "| -->", (i * 120 <= 800) ? i * 120 : (i - 6) * 120, (i * 120 <= 800) ? 30 : 60);
        }

    }

    @Override
    public void run() {

        while (true) {
            try {
                Thread.sleep(0);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (Ventana.iniciado) {
                if (p2.procesos.size() == 10) {

                }
                verificarProcesos();
            }
            repaint();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("X: " + e.getX() + " Y: " + e.getY());

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
