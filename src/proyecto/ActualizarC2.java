package proyecto;

public class ActualizarC2 extends Thread {
    PanelC2 pan;
    int tListo = 0;

    ActualizarC2(PanelC2 pan) {
        this.pan = pan;
    }

    public void run() {
        while (true) {
            try {
                sleep(1);
            } catch (InterruptedException e1) {
                e1.printStackTrace();
            }
            if (tListo != pan.listos.size()) {
                tListo = pan.listos.size();
                try {
                    sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                pan.borrarProce = false;
            }
            tListo = pan.listos.size();
            pan.repaint();
        }
    }
}
