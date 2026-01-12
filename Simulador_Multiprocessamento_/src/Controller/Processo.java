package Controller;

import java.util.concurrent.Semaphore;
public class Processo extends Thread {
	private int id;
	private double res;
	private static Semaphore sm = new Semaphore (1);
	
	public Processo (int i) {
		id = i;
	}
	
	
		public void run () {
			res = id % 3.0;
		
			if (res == 1) {
				calc(200, 1000);
				bd(1000);
				calc(200, 1000);
				bd(1000);
			} else if (res == 2) {
				calc(500, 1500);
				bd(1500);
				calc(500, 1500);
				bd(1500);
				calc(500, 1500);
				bd(1500);
			} else if (res == 0) {
				calc(1000, 2000);
				bd(1500);
				calc(1000, 2000);
				bd(1500);
				calc(1000, 2000);
				bd(1500);
			}
		
	}
	
	public void calc(int tempoMin, int tempoMax) {
		try {
		long tempo = (long) (Math.random() * (tempoMax - tempoMin + 1) + tempoMin);
		System.out.println ("Processo número: " +id +" - fez um cálculo de " +tempo/1000.0 +" segundos");
		Thread.sleep(tempo);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
	}
	
	public void bd(long tempoMax) {
		
		try {
			sm.acquire();
			System.out.println ("Processo número: " +id +" - acessando o bd por  " +tempoMax/1000.0 +" segundo");
			Thread.sleep(tempoMax);
			System.out.println ("Processo número: " +id +" - encerrou o acesso ao bd");
		} 	catch (InterruptedException e) {
			e.printStackTrace();
			} finally {sm.release();}
	}
}
