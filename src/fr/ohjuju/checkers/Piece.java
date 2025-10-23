package fr.ohjuju.checkers;

public class Piece {

    private boolean isWhite;
    private boolean dame;

    public Piece(boolean isWhite, boolean dame){
        this.isWhite = isWhite;
        this.dame = dame;
    }

    public boolean isWhite(){
        return isWhite;
    }

    public void setCouleur(boolean couleur){
        this.isWhite = couleur;
    }

    public boolean getDame(){
        return dame;
    }

    public void setDame(boolean dame){
        this.dame = dame;
    }

}