

public class TicTacToeGame {
    private CellValue [] grille; 
    private GameState gameState;
    private int columns;
    private int lines;
    private int sizeWin;
    private int level;

    public TicTacToeGame(){
        this.lines=3;
        this.columns=3;
        this.grille=new CellValue[9];
        for (int i=0;i < grille.length;i++){
            this.grille[i]=CellValue.EMPTY;
        }
        this.level=0;
        this.sizeWin=3;
        this.gameState=GameState.PLAYING;
    
    }


    
    public TicTacToeGame(int lines, int columns){
        this.lines=lines;
        this.columns=columns;
        this.grille=new CellValue[columns*lines];
        for (int i=0;i < grille.length;i++){
            this.grille[i]=CellValue.EMPTY;
        }
        this.level=0;
        this.sizeWin=3;
        this.gameState=GameState.PLAYING;
    
    }

    public TicTacToeGame(int lines, int columns, int sizeWin){
        this.lines=lines;
        this.columns=columns;
        this.grille=new CellValue[columns*lines];
        for (int i=0;i < grille.length;i++){
            this.grille[i]=CellValue.EMPTY;
        }
        this.level=0;
        this.sizeWin=sizeWin;
        this.gameState=GameState.PLAYING;

    }

    public int getColumns(){
        return this.columns;
    }

    public int getLines(){
        return this.lines;
    }

    public int getSizeWin(){
        return this.sizeWin;
    }

    public int getLevel(){
        return this.level;
    }
    public GameState getGameState(){
        return this.gameState;
    }

    public CellValue nextPlayer(){
        if (this.level%2==0){
            return CellValue.X;
        }
        else{
            return CellValue.O;
        }
    }
    public CellValue valueAt(int i){
        if(i < 0 || i >= this.grille.length){
            return null; 
        }
        return this.grille[i];
    }
   
    public void play(int i){

        if(i < 0 || i > this.grille.length - 1){
            System.out.println("La cellule choisie n'existe pas");
        }
        else if (this.grille[i] != CellValue.EMPTY){
            System.out.println("La cellule a déjà été jouée veuillez en choisir une autre!");
        }
        else{
            this.grille[i] = nextPlayer();
            this.level++;
            setGameState(i);
        }
    }

    private  boolean checkWinner(int indice) {
        int ligne = indice/this.columns;
        int colonne=indice%columns;
        CellValue player=this.grille[indice];
        int j=colonne-1;
        int i =ligne-1;
        int counter=1;

        //Horizontal
        while(j>=0 && this.grille[ligne*this.columns+j]==player){
            counter++;
            j--;

        }
        j=colonne+1;
        while(j<this.columns && this.grille[ligne*this.columns+j]==player){
            counter++;
            j++;
        
        }
        if(counter>=this.sizeWin){
            return true;
        }
        counter=1;

        //Vertical
         while(i>=0 && this.grille[i*this.columns + colonne]==player){
            counter++;
            i--;

         }
         i =ligne+1;
         while(i<this.lines && this.grille[i*this.columns + colonne]==player){
            i++;
            counter++;

         }
         if(counter>=this.sizeWin){
            return true;
        }

        //Diagonale 1

        i=ligne-1;
        j=colonne-1;
        counter=1;
        while(i>=0 && j>=0 && this.grille[i*this.columns + j]==player){
            i--;
            j--;
            counter++;

        }
        i=ligne+1;
        j=colonne+1;

        while(i<this.lines && j<this.columns && this.grille[i*this.columns + j]==player){
            i++;
            j++;
            counter++;

        }

        if(counter>=this.sizeWin){
            return true;
        }

        //Diagonale 2

        i=ligne-1;
        j=colonne+1;
        counter=1;
        while(i>=0 && j<this.columns && this.grille[i*this.columns + j]==player){
            i--;
            j++;
            counter++;

        }

        i=ligne+1;
        j=colonne-1;
        
         while(i<this.lines && j>=0 && this.grille[i*this.columns + j]==player){
            i++;
            j--;
            counter++;

        }

        if(counter>=this.sizeWin){
            return true;
        }
        
        return false;

    }

    private void setGameState(int index){
        
        if (checkWinner(index)){
            if (this.grille[index]==CellValue.X){
                this.gameState=GameState.XWIN;
            }
            else if(this.grille[index]==CellValue.O){
                this.gameState=GameState.OWIN;
            }
        }
        else{
            if(this.level==this.columns*this.lines){
                this.gameState=GameState.DRAW;
            }
            else{
                this.gameState=GameState.PLAYING;

            }
            
            
        }
        
    }


    
    public String toString(){
        String result="";
        for (int i=0; i< this.lines;i++){
            for (int j=0; j<this.columns;j++){
                int index= i* this.columns +j;
                result+="| ";

                if (this.grille[index] == CellValue.X) {
                  result += "X ";
                } else if (this.grille[index] == CellValue.O) {
                  result += "O ";
                } else {
                  result += "  ";
                }

            }
            result += "|\n";

            // séparateur (sauf dernière ligne)
            if (i < this.lines - 1) {
                for(int k = 0; k < this.columns; k++){
                    result += "----";
                }
                result += "-\n";
            }
        }
       
        return result;
    }
}
