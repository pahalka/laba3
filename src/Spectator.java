public final class Spectator extends Inhabitant {
    private int watchedGames;

    public Spectator(String name, Position pos, boolean isMale) {
        super(name, pos, isMale);
    }

    @Override public void doActivity() { watchedGames++; }

    @Override public String toString() {
        return super.toString() + ", просмотрено партий: " + watchedGames;
    }
}