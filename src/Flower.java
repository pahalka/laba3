import java.util.Objects;

public class Flower {

    private String species;
    private boolean isBlooming;
    private Position position;

    public Flower(String s, boolean bloom, Position pos){
        species = s;
        isBlooming = bloom;
        position = pos;
    }

    public Position getPosition(){
        return position;
    }
    public String getSpecies(){
        return species;
    }
    public boolean isBlooming() {
        return isBlooming;
    }

    public void bloom(){
        isBlooming = true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flower other = (Flower) o;
        return isBlooming == other.isBlooming
                && Objects.equals(species, other.species)
                && Objects.equals(position, other.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(species, isBlooming, position);
    }

    @Override
    public String toString() {
        return species + (isBlooming ? " (цветёт)" : " (не цветёт)") + " на позиции " + position;
    }
}
