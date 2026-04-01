import java.util.Scanner; 
public class TicTacToe {

    public static void main(String[] args) {
        int lines,columns,win;
        lines=3;
        columns=3;
        win=3;

        if(args.length>=2){
            lines=Integer.parseInt(args[0]);
            if (lines<=2){
                System.out.println("Valeur invalide usage de la valeur par défaut...");
                lines=3;
            }
            columns=Integer.parseInt(args[1]);
            if (columns<=2){
                System.out.println("Valeur invalide usage de la valeur par défaut...");
                columns=3;
            }

        }
        if(args.length==3){
            win=Integer.parseInt(args[2]);
            if (win<=2){
                System.out.println("Valeur invalide usage de la valeur par défaut...");
                win=3;
            }
        }
        if(args.length>3){
            System.out.println("Plusieurs arguments sont donnés uniquement les 3 premiers seront utilisés");

        }

        TicTacToeGame game = new TicTacToeGame(lines, columns, win);
        Scanner player = new Scanner(System.in);
        while (game.getGameState() == GameState.PLAYING) {
            System.out.println(game);
            System.out.println("Joueur " + game.nextPlayer() + ", choisissez une case :");
        
            int move = player.nextInt();
            int index = move - 1;
        
            while(index < 0 || index >= lines*columns 
                  || game.valueAt(index) != CellValue.EMPTY){
        
                System.out.println("Coup invalide, réessaie :");
                move = player.nextInt();
                index = move - 1;
            }
        
            game.play(index);
        }
        System.out.println(game);
        if (game.getGameState() == GameState.XWIN) {
            System.out.println("X a gagné !");
        } else if (game.getGameState() == GameState.OWIN) {
            System.out.println("O a gagné !");
        } else {
            System.out.println("Match nul !");
        }

        player.close();

    }
    
}
