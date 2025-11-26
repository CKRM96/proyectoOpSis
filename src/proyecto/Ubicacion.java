package proyecto;

public class Ubicacion {
	ProcesosC2 p;
	boolean disponible;
	int ub, x, y;
	
	public Ubicacion(int x, int y, int ub, ProcesosC2 p) {
		this.x=x;
		this.y=y;
		this.ub=ub;
		this.p=p;
		disponible=true;
	}

}
