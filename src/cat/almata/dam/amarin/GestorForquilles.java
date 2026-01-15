
package cat.almata.dam.amarin;

public class GestorForquilles {
	
	private int forquillesTotal;
	private int forquillesOcupades;
	
	public GestorForquilles(int forquillesTotal) {
		this.forquillesTotal=forquillesTotal;
		forquillesOcupades = 0;
	}
	public synchronized boolean forquillesDisponibles() {
		return forquillesOcupades<forquillesTotal;
	}
	
	public synchronized void agafaForquilla(int numPer) {
			
			if(forquillesOcupades>=forquillesTotal)
				try {
					wait();
				} catch (InterruptedException e) {
					System.out.println("Hi ha hagut un error inesperat i s'ha interromput el thread de la persona "+numPer);
				}
			forquillesOcupades++;
			notifyAll();
			
	}
	public synchronized void tornaForquilla(int numPer) {
		forquillesOcupades--;
		notifyAll();
}

}
