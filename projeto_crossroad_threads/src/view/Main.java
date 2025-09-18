package view;

import controller.SentidoThread;

public class Main {

	public static void main(String[] args) {
		
		for(int i = 0; i < 4; i++) {
			SentidoThread st = new SentidoThread();
			st.start();	
		}
		
	}
	
}
