import enums.PieceColor;
import enums.PieceType;
import exceptions.ChessRuleException;
import exceptions.InvalidCoordinateException;
import interfaces.ChessPlayer;
import interfaces.Lecturer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private ChessExpert expert() { return new ChessExpert("Мастер", new Position(0, 0), true, 90); }
    private Child child() { return new Child("Малыш", new Position(0, 0), true, 10); }
    private Cell cell(int x, int y, Inhabitant... people) {
        return new Cell(new Building[]{}, new ChessTable[]{}, new Position(x, y), people, new Flower[]{});
    }

    @Test void positionEqualsAndHashCode() {
        Position a = new Position(1, 2), b = new Position(1, 2);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test void bloomChangesState() {
        Flower f = new Flower("ромашка", false, new Position(0, 0));
        assertFalse(f.isBlooming());
        f.bloom();
        assertTrue(f.isBlooming());
    }

    @Test
    void bloomAffectsEquals() {
        Flower a = new Flower("ромашка", false, new Position(0, 0));
        Flower b = new Flower("ромашка", false, new Position(0, 0));
        assertEquals(a, b);
        a.bloom();
        assertNotEquals(a, b);
        b.bloom();
        assertEquals(a, b);
    }

    @Test void buildingArrayConstructorFillsResidents() {
        Building b = new Building(new Position(0, 0), PieceType.ROOK, PieceColor.WHITE, new Inhabitant[]{child()});
        assertEquals(1, b.getResidents().size());
    }

    @Test void addResidentIgnoresDuplicate() {
        Building b = new Building(new Position(0, 0), PieceType.ROOK, PieceColor.WHITE, new Inhabitant[]{});
        Child c = child();
        b.addResident(c);
        b.addResident(c);
        assertEquals(1, b.getResidents().size());
    }

    @Test void thirdPlayerThrows() throws Exception {
        ChessTable t = new ChessTable(new Position(1, 1));
        t.addPlayer(expert());
        t.addPlayer(child());
        assertThrows(ChessRuleException.class, () -> t.addPlayer(child()));
    }

    @Test void playGameNeedsTwoPlayers() throws Exception {
        ChessTable t = new ChessTable(new Position(1, 1));
        t.addPlayer(expert());
        assertThrows(ChessRuleException.class, t::playGame);
    }

    @Test void playGameReturnsOneOfPlayers() throws Exception {
        ChessTable t = new ChessTable(new Position(1, 1));
        ChessPlayer e = expert(), c = child();
        t.addPlayer(e);
        t.addPlayer(c);
        ChessPlayer w = t.playGame();
        assertTrue(w == e || w == c);
    }

    @Test void strongerPlayerWinsMoreOften() throws Exception {
        ChessTable t = new ChessTable(new Position(1, 1));
        ChessPlayer e = expert(), c = child();
        t.addPlayer(e);
        t.addPlayer(c);
        int wins = 0;
        for (int i = 0; i < 1000; i++) {
            if (t.playGame() == e) wins++;
        }
        assertTrue(wins > 800, "мастер выиграл только " + wins);
    }

    @Test void getCellOutOfBoundsThrows() {
        City city = new City(new Cell[]{cell(0, 0)});
        assertThrows(InvalidCoordinateException.class, () -> city.getCell(new Position(9, 9)));
    }

    @Test void populationSumsVisitors() {
        City city = new City(new Cell[]{cell(0, 0, expert(), child()), cell(1, 0)});
        assertEquals(2, city.getPopulation());
    }

    @Test void doActivityIsPolymorphic() {
        for (Inhabitant p : new Inhabitant[]{expert(), child()}) {
            int before = ((ChessPlayer) p).getSkillLevel();
            p.doActivity();
            assertTrue(((ChessPlayer) p).getSkillLevel() > before);
        }
    }

    @Test void lectureRaisesSkill() {
        Child c = child();
        Lecturer l = expert();
        int before = c.getSkillLevel();
        l.giveLecture(new Child[]{c});
        assertTrue(c.getSkillLevel() > before);
    }
}