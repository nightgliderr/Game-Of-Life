public class Cell
{
    private int currentState, nextState;
    private Cell n, ne, e, se, s, sw, w, nw;
    
    private static final int LIVE = 1;
    private static final int DEAD = 0;

    public Cell()
    {
        currentState = DEAD;
        nextState = DEAD;
        n = ne = e = se = s = sw = w = nw = null;
    }    
    
    public int getCurrentState()
    {
        return currentState;
    }
    
    public void setCurrentState(int n)
    {
        currentState = n;
    }
    
    public void nextState()
    {
      switch (sumOfNeighbors())
      {
         case 0:
         case 1:
            nextState = DEAD;
            break;
         case 2:
            nextState = currentState;
            break;
         case 3:
            nextState = LIVE;
            break;
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            nextState = DEAD;
            break;
      }
    }
    
    private int sumOfNeighbors()
    {
      int sum = 0;
         for (Cell link : new Cell[]{n, ne, e, se, s, sw, w, nw})
            sum += (link == null) ? 0 : link.currentState;
      return sum;
    }
    
    public void changeState()
    {
      currentState = nextState;
      nextState = DEAD;
    }
    
    public void placeCell(Cell n, Cell ne, Cell e, Cell se, Cell s, Cell sw, Cell w, Cell nw)
    {
        this.n = n;
        this.ne = ne;
        this.e = e;
        this.se = se;
        this.s = s;
        this.sw = sw;
        this.w = w;
        this.nw = nw;
    }
    
   
}
