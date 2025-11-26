package proyecto;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class ProcesosC2 extends Thread implements Comparable<ProcesosC2> {

    String status;
    int memoria[] = {64, 128, 256, 512};
    int[] categoria = {20, 30, 40, 50};
    int ID, q, suc1, suc2, pri, ttp, ttsuc1, ttsuc2, ttbs, ttls, ramInt, progreso, tq = 0, proc, localidades;
    LocalTime horainicioProce, his1, his2, hibs, hils;
    boolean primero = false, ram = false, tQ = false, ter=false,ult=false;

    public ProcesosC2(int Id, LocalTime hip) {
        ID = Id;
        this.horainicioProce = hip;
        alta();

    }

    void alta() {
        progreso = 0;
        ttp = (int) (Math.random() * 30 + 180);
        q = 5;
        pri = (int) (Math.random() * 11);
        status = "";
        suc1 = categoria[(int) (Math.random() * 4)];
        his1 = horainicioProce.plusSeconds((int) (Math.random() * 30 + 30));
        if (suc1 == 50) {
            ttsuc1 = 120;
        } else {
            ttsuc1 = (int) (Math.random() * 20 + 20);
        }
        suc2 = categoria[(int) (Math.random() * 4)];
        his2 = his1.plusSeconds(ttsuc1 + (int) (Math.random() * 30 + 30));
        if (suc2 == 50) {
            ttsuc2 = 120;
        } else {
            ttsuc2 = (int) (Math.random() * 20 + 20);
        }
        hibs = his2.plusSeconds(ttsuc2 + (int) (Math.random() * 30 + 30));
        ttbs = (int) (Math.random() * 20 + 20);
        hils = hibs.plusSeconds(ttbs + (int) (Math.random() * 30 + 30));
        ttls = (int) (Math.random() * 20 + 20);
        ramInt = memoria[(int) (Math.random() * 4)];
        localidades = ramInt / 32;

    }

    public void actualizarHora(LocalTime v, int c) {
        if (c == 1) {
            long dif = horainicioProce.until(v, ChronoUnit.SECONDS);
            System.out.println(dif);
            horainicioProce = v;
            his1 = his1.plusSeconds(dif);
            his2 = his2.plusSeconds(dif);
            hibs = hibs.plusSeconds(dif);
            hils = hils.plusSeconds(dif);
        }
        if (c == 7) {
            long dif = his1.until(v, ChronoUnit.SECONDS);
            his1 = v;
            his2 = his2.plusSeconds(dif);
            hibs = hibs.plusSeconds(dif);
            hils = hils.plusSeconds(dif);
        }
        if (c == 10) {
            long dif = his2.until(v, ChronoUnit.SECONDS);
            his2 = v;
            hibs = hibs.plusSeconds(dif);
            hils = hils.plusSeconds(dif);
        }
        if (c == 12) {
            long dif = hibs.until(v, ChronoUnit.SECONDS);
            hibs = v;
            hils = hils.plusSeconds(dif);
        }
        if (c == 14) {
            long dif = hils.until(v, ChronoUnit.SECONDS);
            hils = v;
        }
    }

    public void actualizarDatos(int d, int c) {
        if (c == 2) {
            if (d >= 180 && d <= 210) {
                ttp = d;
            }
        }
        if (c == 3) {
            if (d >= 180 && d <= 210) {
                ttp = d;
            }
        }
        if (c == 4) {
            if (d >= 0 && d <= 10) {
                pri = d;
            }
        }
        if (c == 6) {
            if (d == 40 || d == 20 || d == 30 || d == 50) {
                if (d != 50) {
                    ttsuc1 = (int) (Math.random() * 20 + 20);
                    suc1 = d;
                    actualizarHora(his1.plusSeconds(ttsuc1 + (int) (Math.random() * 30 + 30)), 10);
                } else {
                    if (d == 50) {
                        ttsuc1 = 120;
                        suc1 = d;
                        actualizarHora(his1.plusSeconds(ttsuc1 + (int) (Math.random() * 30 + 30)), 10);
                    }
                }
            }

        }
        if (c == 8) {
            if (d >= 20 && d <= 40) {
                if (suc1 != 50) {
                    ttsuc1 = d;
                    actualizarHora(his1.plusSeconds(ttsuc1 + (int) (Math.random() * 30 + 30)), 10);
                }
            }
        }
        if (c == 9) {
            if (d == 40 || d == 20 || d == 30 || d == 50) {
                if (d != 50) {
                    ttsuc2 = (int) (Math.random() * 20 + 20);
                    suc2 = d;
                    actualizarHora(his2.plusSeconds(ttsuc2 + (int) (Math.random() * 30 + 30)), 12);
                } else {
                    if (d == 50) {
                        ttsuc2 = 120;
                        suc2 = d;
                        actualizarHora(his2.plusSeconds(ttsuc2 + (int) (Math.random() * 30 + 30)), 12);
                    }
                }
            }
        }
        if (c == 11) {
            if (d >= 20 && d <= 40) {
                if (suc2 != 50) {
                    ttsuc2 = d;
                    actualizarHora(his2.plusSeconds(ttsuc2 + (int) (Math.random() * 30 + 30)), 12);
                }
            }
        }
        if (c == 13) {
            if (d >= 20 && d <= 40) {
                ttbs = d;
                actualizarHora(hibs.plusSeconds(ttbs + (int) (Math.random() * 30 + 30)), 14);
            }
        }
        if (c == 15) {
            if (d >= 20 && d <= 40) {
                ttls = d;
            }
        }
        if (c == 16) {
            if (d == 128 || d == 256 || d == 512 || d == 64) {
                ramInt = d;
                localidades = ramInt / 32;
            }
        }
    }

    public boolean quantum() {
        tQ = true;
        if (tq <= 0) {
            tQ = false;
            tq = 5;
            return true;
        } else {
            return false;
        }
    }

    public int getTq() {
        return tq;
    }

    public void setTq(int tq) {
        this.tq = tq;
        q = tq;
    }

    public boolean istQ() {
        return tQ;
    }

    public void settQ(boolean tQ) {
        this.tQ = tQ;
    }

    public int getProc() {
        return proc;
    }

    public void setProc(int proc) {
        this.proc = proc;
    }

    public int getProgreso() {
        return progreso;
    }

    public void setProgreso(int progreso) {
        this.progreso = progreso;
    }

    public void setPrimero(boolean prim) {
        primero = prim;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getQ() {
        return q;
    }

    public int getSuc1() {
        return suc1;
    }

    public void setSuc1(int suc1) {
        this.suc1 = suc1;
    }

    public int getSuc2() {
        return suc2;
    }

    public void setSuc2(int suc2) {
        this.suc2 = suc2;
    }

    public int getPri() {
        return pri;
    }

    public void setPri(int pri) {
        this.pri = pri;
    }

    public int getTtp() {
        return ttp;
    }

    public void setTtp(int ttp) {
        this.ttp = ttp;
    }

    public int getTtsuc1() {
        return ttsuc1;
    }

    public void setTtsuc1(int ttsuc1) {
        this.ttsuc1 = ttsuc1;
    }

    public int getTtsuc2() {
        return ttsuc2;
    }

    public void setTtsuc2(int ttsuc2) {
        this.ttsuc2 = ttsuc2;
    }

    public int getTtbs() {
        return ttbs;
    }

    public void setTtbs(int ttbs) {
        this.ttbs = ttbs;
    }

    public int getTtls() {
        return ttls;
    }

    public void setTtls(int ttls) {
        this.ttls = ttls;
    }

    public int getRamInt() {
        return ramInt;
    }

    public void setRamInt(int ramInt) {
        this.ramInt = ramInt;
    }

    public LocalTime getHorainicioProce() {
        return horainicioProce;
    }

    public void setHorainicioProce(LocalTime horainicioProce) {
        this.horainicioProce = horainicioProce;
    }

    public LocalTime getHis1() {
        return his1;
    }

    public void setHis1(LocalTime his1) {
        this.his1 = his1;
    }

    public LocalTime getHis2() {
        return his2;
    }

    public void setHis2(LocalTime his2) {
        this.his2 = his2;
    }

    public LocalTime getHibs() {
        return hibs;
    }

    public void setHibs(LocalTime hibs) {
        this.hibs = hibs;
    }

    public LocalTime getHils() {
        return hils;
    }

    public void setHils(LocalTime hils) {
        this.hils = hils;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public int compareTo(ProcesosC2 o) {
        if (pri < o.getPri()) {
            return -1;
        }
        if (pri > o.getPri()) {
            return 1;
        }
        return 0;
    }

    public void run() {
        while (true) {
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (tQ && ttp > 0) {
                tq--;
                ttp--;
                q = tq;
            }
            if (progreso == 2) {
                ttsuc1--;
            }
            if (progreso == 4) {
                ttsuc2--;
            }
            if (progreso == 6) {
                ttbs--;
            }
            if (progreso == 8) {
                ttls--;
            }
        }
    }

}
