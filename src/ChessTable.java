import exceptions.ChessRuleException;
import interfaces.ChessPlayer;
import java.util.Objects;

public class ChessTable {
    private Position position;
    private ChessPlayer firstPlayer;
    private ChessPlayer secondPlayer;
    private int gamesPlayed;

    public ChessTable(Position pos) {
        position = pos;
        gamesPlayed = 0;
    }

    public Position getPosition() { return position; }

    public boolean isOccupied() {
        return firstPlayer != null && secondPlayer != null;
    }

    public void addPlayer(ChessPlayer player) throws ChessRuleException {
        if (player == firstPlayer || player == secondPlayer) {
            throw new ChessRuleException("нельзя играть сам с собой");
        }
        if (isOccupied()) {
            throw new ChessRuleException("Стол занят");
        }
        if (firstPlayer == null) firstPlayer = player;
        else secondPlayer = player;
    }

    public void removePlayer(ChessPlayer player) {
        if (firstPlayer == player) firstPlayer = null;
        if (secondPlayer == player) secondPlayer = null;
    }

    public ChessPlayer playGame() throws ChessRuleException {
        if (!isOccupied()) {
            throw new ChessRuleException("Игроков недостаточно");
        }
        gamesPlayed++;
        return (firstPlayer.getSkillLevel() * (Math.random() + 0.2f)
                - secondPlayer.getSkillLevel() * (Math.random() + 0.2f)) <= 0
                ? secondPlayer : firstPlayer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChessTable other = (ChessTable) o;
        return gamesPlayed == other.gamesPlayed
                && Objects.equals(position, other.position)
                && Objects.equals(firstPlayer, other.firstPlayer)
                && Objects.equals(secondPlayer, other.secondPlayer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position, firstPlayer, secondPlayer, gamesPlayed);
    }

    @Override public String toString() { return "Стол на позиции " + position; }
}