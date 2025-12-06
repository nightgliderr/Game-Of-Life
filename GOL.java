import javax.swing.*;

public class GOL
{
    private static final int BOARDSIZE = 50;
    private static final int PIXELCOUNT = 400;
    
    public static void main(String[] args)
    {
	    JFrame frame = new JFrame("Game of Life");
	    GameModel model = new GameModel(BOARDSIZE);
	    model.seedPopulation();  // initial board pattern
	    GameView view = new GameView(model, PIXELCOUNT);
	    frame.add(view);  // place view in frame
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                          // what to do when window is closed
	    frame.pack();     // prepare the frame for viewing
	    frame.setVisible(true); // make the frame visible
    }
}
