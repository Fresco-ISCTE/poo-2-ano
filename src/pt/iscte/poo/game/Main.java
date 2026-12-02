package pt.iscte.poo.game;

import pt.iscte.poo.gui.ImageGUI;

public class Main {

	/**
	 * Ponto de entrada: regista o motor de jogo na GUI e arranca o jogo.
	 * @param args argumentos da linha de comandos (nao usados)
	 */
	public static void main(String[] args) {
		ImageGUI gui = ImageGUI.getInstance();
		gui.setStatusMessage("Good luck!");
		gui.registerObserver(GameEngine.getInstance());
		gui.go();
	}
	
}
