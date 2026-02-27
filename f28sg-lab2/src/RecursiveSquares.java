import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Rectangle2D;

public class RecursiveSquares extends Frame {

	public RecursiveSquares() {
		setSize(300, 300);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent windowEvent) {
				System.exit(0);
			}
		});
	}

	/**
	 * This method draws a square with a smaller square in each corner
	 * @param g the Graphics2D object to draw on
	 * @param xPosition the x-coordinate of the top left corner of the square
	 * @param yPosition the y-coordinate of the top left corner of the square
	 * @param length the length of the side of the square
	 * @param n the order of the recursive pattern
	 */
	private void drawSquare(Graphics2D g, int xPosition, int yPosition, int length, int n) {
		/* Check to see if the base case has been reached */
		if(n==0){
			return;
		}

		// Otherwise, the recursive case
		// Step 1: draw the square with:
		g.draw(new Rectangle2D.Double(xPosition, yPosition, length, length));

		// Step 2: make recursive calls to draw 4 smaller squares next time.
		int x = xPosition;
		int y = yPosition;
		int length2 = length/4;
		int length3 = 3*length/4;
		length = length/2;
		n--;

		drawSquare(g, x-length2, y-length2, length, n);
		drawSquare(g, x-length2, y+length3, length, n);
		drawSquare(g, x+length3, y-length2, length, n);
		drawSquare(g, x+length3, y+length3, length, n);

	}


	@Override
	public void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		// recursive pattern of order n
		int n = 5;
		drawSquare(g2, 100, 100, 100, n);
	}

	public static void main(String[] args) {
		RecursiveSquares squaresGUI = new RecursiveSquares();
		squaresGUI.setVisible(true);
	}
}
