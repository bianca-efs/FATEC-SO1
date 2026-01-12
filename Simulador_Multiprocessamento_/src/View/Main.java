package View;

import Controller.Processo;
public class Main {
	public static void main(String [] args) {
		
		for (int i = 1; i <= 21; i++) {
			Processo p = new Processo (i);
			p.start();
		}
	}

}
