import exceptions.InvalidCoordinateException;

import java.util.Arrays;

public class City {
    private Cell[] cells;

    public City(Cell[] cityCells){
        cells = cityCells;

    }

    public Cell[] getCells() {
        return cells;
    }
    public int getPopulation(){
        int population = 0;
        for (Cell c:cells){
            population += c.getVisitors().size();
        }
        return population;
    }
    public Cell getCell(Position p) {
        for (Cell c : cells) {
            if (c.getPosition().equals(p)) {
                return c;
            }
        }
        throw new InvalidCoordinateException(p.x(), p.y());
    }
    public void move(Inhabitant who, Position where) throws InvalidCoordinateException {
        Cell from = getCell(who.getPosition());
        Cell to = getCell(where);
        from.removeVisitor(who);
        who.goTo(where);
        to.addVisitor(who);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return Arrays.equals(cells, other.cells);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cells);
    }

    @Override
    public String toString() {
        return "Шахматный городок: " + cells.length + " клеток, жителей " + getPopulation();
    }
}
