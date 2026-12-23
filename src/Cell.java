import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class Cell {
    private Building[] buildings;
    private ArrayList<ChessTable> tables;
    private Position position;
    private ArrayList<Inhabitant> visitors;
    private Flower[] flowers;

    public Cell(Building[] buildings, ChessTable[] tables, Position pos,
                  Inhabitant[] people, Flower[] flowers) {
        this.buildings = buildings;
        this.position = pos;
        this.flowers = flowers;
        this.tables = new ArrayList<>(Arrays.asList(tables));
        this.visitors = new ArrayList<>(Arrays.asList(people));
    }


    public ArrayList<Inhabitant> getVisitors() {
        return visitors;
    }
    public Position getPosition() {
        return position;
    }
    public Flower[] getFlowers() {
        return flowers;
    }
    public Building[] getBuildings() {
        return buildings;
    }
    public ArrayList<ChessTable> getTables() {
        return tables;
    }

    public void removeVisitor(Inhabitant p){
        if (visitors.contains(p)){visitors.remove(p);}
    }
    public void addVisitor(Inhabitant p){
        if (!visitors.contains(p)){visitors.add(p);}
    }
    public void removeTable(ChessTable p){
        if (tables.contains(p)){tables.remove(p);}
    }
    public void placeTable(ChessTable p){
        if (!tables.contains(p)){tables.add(p);}
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cell other = (Cell) o;
        return Arrays.equals(buildings, other.buildings)
                && Arrays.equals(flowers, other.flowers)
                && Objects.equals(position, other.position)
                && Objects.equals(tables, other.tables)
                && Objects.equals(visitors, other.visitors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(buildings), tables, position, visitors, Arrays.hashCode(flowers));
    }

    @Override
    public String toString() {
        return "Клетка " + position + ": зданий " + buildings.length
                + ", цветов " + flowers.length
                + ", столов " + tables.size()
                + ", посетителей " + visitors.size();
    }

}
