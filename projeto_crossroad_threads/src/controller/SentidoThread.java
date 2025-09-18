package controller;

import java.util.concurrent.Semaphore;

public class SentidoThread extends Thread{

	private long idCarro = threadId();
	private static Semaphore sentido = new Semaphore(1);
	private static int direcao;
	
	public SentidoThread() {
		super();
	}
	
	public void run() {
		
		try {
			carroAndando();
			
			if(direcao > 3) {
				System.out.println("Todos os  carros fizeram o cruzamento.");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	private void carroAndando() {
		
		try {
			sentido.acquire();
			
			System.out.print("#"+idCarro + ": Está atravessando para ");
			
			if(direcao == 0) {
				System.out.print("direita");
				direcao++;
			}else if(direcao == 1) {
				System.out.print("baixo");
				direcao++;
			}else if(direcao == 2) {
				System.out.print("esquerda");
				direcao++;
			}else {
				System.out.print("cima");
				direcao++;
			}
			
			System.out.println();
			
			sleep(3000);
			System.out.println("#" + idCarro+ ": Terminou de atravessar");
			
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}finally {
			sentido.release();
		}
		
	}

	
	
	
	
	
}
