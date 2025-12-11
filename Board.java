public class Board
{
    public Cell board[][];

    public Board(int n)
    {
        board = new Cell[n][n];
        
        for (int row = 0; row < n; row++)
            for (int col = 0; col < n; col++)
                board[row][col] = new Cell();

        for (int row = 0; row < n; row++)
                    for (int col = 0; col < n; col++)
                        board[row][col].placeCell((row > 0 ? board[row - 1][col] : null),    //n
                            (row > 0 ? board[row - 1][(col + 1) % n] : null),                //ne
                            board[row][(col + 1) % n],                                       //e  
                            (row < n - 1 ? board[row + 1][(col + 1) % n] : null),            //se
                            (row < n - 1 ? board[row + 1][col] : null),                      //s
                            (row < n - 1 ? board[row + 1][(col - 1 + n) % n] : null),        //sw
                            board[row][(col - 1 + n) % n],                                   //w 
                            (row > 0 ? board[row - 1][(col - 1 + n) % n] : null));           //nw 
    }

    
    public void nextState()
    {
        for (int row = 0; row < board.length; row++)
            for (int col = 0; col < board[row].length; col++)
                board[row][col].nextState();
    }
    
    public void changeState()
    {
        for (int row = 0; row < board.length; row++)
            for (int col = 0; col < board[row].length; col++)
                board[row][col].changeState();
    }
    
    public void display()
    {
        for (int row = 0; row < board.length; row++)
        {
            for (int col = 0; col < board[row].length; col++)
                System.out.print(board[row][col]);
            System.out.println();
        }
    }
}
