// the Game Model is the underlying system of rules and player interactions

public class GameModel
{
    private int boardSize;
    
    private Board game;
    
    private static final int LIVE = 1;
    private static final int DEAD = 0;

    public GameModel (int size) 
    {
        boardSize = size;
        game = new Board(boardSize);
    }

    public void seedPopulation()
    {
        /*
        game.board[4][4].setCurrentState(LIVE);  // row, column
        game.board[4][5].setCurrentState(LIVE);  // seed initialization
        game.board[4][6].setCurrentState(LIVE);
        game.board[5][4].setCurrentState(LIVE);
        game.board[5][5].setCurrentState(LIVE);
        game.board[6][5].setCurrentState(LIVE);
        game.board[6][6].setCurrentState(LIVE);
        */
        game.board[6][2].setCurrentState(LIVE);  // alternative pattern
        game.board[6][3].setCurrentState(LIVE);  // a glider gun
        game.board[7][2].setCurrentState(LIVE);
        game.board[7][3].setCurrentState(LIVE);
        
        game.board[4][14].setCurrentState(LIVE);
        game.board[4][15].setCurrentState(LIVE);
        game.board[5][13].setCurrentState(LIVE);
        game.board[5][17].setCurrentState(LIVE);
        game.board[6][12].setCurrentState(LIVE);
        game.board[6][18].setCurrentState(LIVE);
        game.board[7][12].setCurrentState(LIVE);
        game.board[7][16].setCurrentState(LIVE);
        game.board[7][18].setCurrentState(LIVE);
        game.board[7][19].setCurrentState(LIVE);
        game.board[8][12].setCurrentState(LIVE);
        game.board[8][18].setCurrentState(LIVE);
        game.board[9][13].setCurrentState(LIVE);
        game.board[9][17].setCurrentState(LIVE);
        game.board[10][14].setCurrentState(LIVE);
        game.board[10][15].setCurrentState(LIVE);
      
        game.board[2][26].setCurrentState(LIVE);
        game.board[3][24].setCurrentState(LIVE);
        game.board[3][26].setCurrentState(LIVE);
        game.board[4][22].setCurrentState(LIVE);
        game.board[4][23].setCurrentState(LIVE);
        game.board[5][22].setCurrentState(LIVE);
        game.board[5][23].setCurrentState(LIVE);
        game.board[6][22].setCurrentState(LIVE);
        game.board[6][23].setCurrentState(LIVE);
        game.board[7][24].setCurrentState(LIVE);
        game.board[7][26].setCurrentState(LIVE);
        game.board[8][26].setCurrentState(LIVE);
        
        game.board[4][36].setCurrentState(LIVE);
        game.board[4][37].setCurrentState(LIVE);
        game.board[5][36].setCurrentState(LIVE);
        game.board[5][37].setCurrentState(LIVE);
    }

    public void nextGeneration() 
    {
        game.nextState();

        game.changeState();
    }

    public void setCell(int i, int j, boolean b) 
    {
        game.board[j][i].setCurrentState(b ? LIVE : DEAD);  // swing game board is coord flipped
                                            // LIVE is true; DEAD (empty) is false
    }

    public boolean getCell(int i, int j) 
    {
        if (game.board[j][i].getCurrentState() == 1)  // swing game board is coord flipped
            return true;                    // LIVE is true; DEAD (empty) is false
        return false;
    }

    public int getWidth()
    {
        return boardSize;
    }

    public int getHeight() 
    {
        return boardSize;
    }
}
