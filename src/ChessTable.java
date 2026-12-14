import exceptions.ChessRuleException;

import java.util.Objects;

public class ChessTable {

    private Position position;
    private Inhabitant firstPlayer;
    private Inhabitant secondPlayer;
    private int gamesPlayed;

    public ChessTable(Position pos){
        position = pos;
        gamesPlayed = 0;
    }

    public Position getPosition(){
        return position;
    }
    public boolean isOccupied(){
        if (firstPlayer == null || secondPlayer == null){
            return false;
        }
        return true;
    }

    public void addPlayer(Inhabitant player) throws ChessRuleException {

        if (player == firstPlayer || player == secondPlayer) {
            throw new ChessRuleException("нельзя играть сам с собой");
        }

        if (isOccupied()) {
            throw new ChessRuleException("Стол занят");
        } else {
            if(firstPlayer == null){ firstPlayer = player;}
            else{secondPlayer = player;}
        }
    }
    public void removePlayer(Inhabitant player) {
        if(firstPlayer == player){firstPlayer = null;}
        if(secondPlayer == player){secondPlayer = null;}
    }

    public Inhabitant playGame() throws ChessRuleException{
        if (!isOccupied()){
            throw new ChessRuleException("Игроков недостаточно");
        }
        gamesPlayed++;
        Inhabitant winner = (firstPlayer.getSkillLevel()*(Math.random() + 0.2f) - secondPlayer.getSkillLevel()*(Math.random() + 0.2f)) <= 0 ? secondPlayer: firstPlayer;
        return winner;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChessTable other = (ChessTable) o;
        return Objects.equals(position, other.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position);
    }

    @Override
    public String toString() {
        return "Стол на позиции " + position;
    }
}
