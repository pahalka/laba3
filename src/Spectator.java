import java.util.Objects;

public final class Spectator extends Inhabitant {
    private int watchedGames;

    public Spectator(String name, Position pos, boolean isMale) {
        super(name, pos, isMale);
    }

    @Override public void doActivity() { watchedGames++; }

    @Override public String toString() {
        return super.toString() + ", просмотрено партий: " + watchedGames;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spectator other = (Spectator) o;
        return super.equals(other) && Objects.equals(watchedGames, other.watchedGames);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), watchedGames);
    }
}