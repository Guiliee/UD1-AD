package programaJava;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;

	public Main() {
		JLabel lblSaludo = new JLabel("Hola Mundo. Creando mi primer ejemplo");
	    add(lblSaludo);
	    this.setSize(400,200);
	    this.setTitle("JFrame");
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    this.setVisible(true);
	}

	public static void main(String[] args) {
	    @SuppressWarnings("unused")
	    Main main = new Main();
	}

}