package proyecto;

public class Nodo implements Comparable<Nodo>{
	Nodo ant=null;
	Nodo sig=null;
	int inicio, tamaño, idP;
	
	public Nodo(int inicio, int tamaño) {
		this.inicio=inicio;
		this.tamaño=tamaño;
		idP=0;
		
	}
	
	public Nodo(int inicio, int tamaño, int idP) {
		
	}

	@Override
	public int compareTo(Nodo o) {
		if (inicio < o.inicio)
			return -1;
		if (inicio > o.inicio)
			return 1;
		return 0;
	}
	@Override
	public String toString() {
		return "PROCESO: "+idP+" INICIO: "+inicio+" TAMAÑO: "+tamaño;
	}
	

}
