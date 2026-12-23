import java.util.Objects;

public abstract class Inhabitant {
    private String name;
    private Position position;
    private boolean isMale;

    public Inhabitant(String name, Position pos, boolean isMale) {
        this.name = name;
        this.position = pos;
        this.isMale = isMale;
    }

    public String getName() { return name; }
    public Position getPosition() { return position; }
    public boolean isMale() { return isMale; }

    public void goTo(Position pos) { position = pos; }

    public abstract void doActivity();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inhabitant other = (Inhabitant) o;
        return isMale == other.isMale && Objects.equals(name, other.name) && Objects.equals(position, other.position) ;
    }

    @Override
    public int hashCode() { return Objects.hash(name, isMale, position); }

    @Override
    public String toString() {
        return (isMale ? "Мужчина " : "Женщина ") + name + " на " + position;
    }
}