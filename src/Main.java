import enums.PieceColor;
import enums.PieceType;
import exceptions.ChessRuleException;
import exceptions.InvalidCoordinateException;
import interfaces.ChessPlayer;

public class Main {
    public static void main(String[] args) {
        ChessExpert master1 = new ChessExpert("Шахматист Олег", new Position(0, 0), true, 90);
        ChessExpert master2 = new ChessExpert("Шахматистка Галя", new Position(1, 0), false, 85);
        Child child1 = new Child("Малыш Дмитрий", new Position(0, 0), true, 10);
        Child child2 = new Child("Малышка Анна", new Position(1, 0), false, 30);
        Spectator spectator = new Spectator("Зритель Ахмед", new Position(0, 1), true);

        Building houseRook = new Building(new Position(0, 0), PieceType.ROOK, PieceColor.WHITE, new Inhabitant[]{master1, child1});
        Building houseQueen = new Building(new Position(1, 0), PieceType.QUEEN, PieceColor.BLACK, new Inhabitant[]{master2, child2});
        Building knight1 = new Building(new Position(0, 1), PieceType.KNIGHT, PieceColor.BLACK, new Inhabitant[]{spectator});
        Building knight2 = new Building(new Position(0, 1), PieceType.KNIGHT, PieceColor.WHITE, new Inhabitant[]{});
        Building fence = new Building(new Position(1, 1), PieceType.PAWN, PieceColor.WHITE, new Inhabitant[]{});

        ChessTable table1 = new ChessTable(new Position(1, 1));
        ChessTable table2 = new ChessTable(new Position(1, 1));
        Flower f1 = new Flower("ромашка", false, new Position(1, 1));
        Flower f2 = new Flower("роза", false, new Position(1, 1));

        Cell c00 = new Cell(new Building[]{houseRook}, new ChessTable[]{}, new Position(0, 0), new Inhabitant[]{master1, child1}, new Flower[]{});
        Cell c10 = new Cell(new Building[]{houseQueen}, new ChessTable[]{}, new Position(1, 0), new Inhabitant[]{master2, child2}, new Flower[]{});
        Cell c01 = new Cell(new Building[]{knight1, knight2}, new ChessTable[]{}, new Position(0, 1), new Inhabitant[]{spectator}, new Flower[]{});
        Cell c11 = new Cell(new Building[]{fence}, new ChessTable[]{table1, table2}, new Position(1, 1), new Inhabitant[]{}, new Flower[]{f1, f2});

        City city = new City(new Cell[]{c00, c10, c01, c11});
        System.out.println(city);

        Cell target = city.getCell(new Position(1, 1));
        for (Child ch : new Child[]{child1, child2}) {
            city.move(ch, target.getPosition());
        }
        System.out.println("Малыши пришли к столикам: " + target);

        city.move(master2, target.getPosition());
        System.out.println("До лекции: " + child1 + "; " + child2);
        master2.giveLecture(new Child[]{child1, child2});
        System.out.println("После лекции: " + child1 + "; " + child2);

        city.move(master1, target.getPosition());
        try {
            table1.addPlayer(master1);
            table1.addPlayer(child1);
            table2.addPlayer(master2);
            table2.addPlayer(child2);
            ChessPlayer w1 = table1.playGame();
            ChessPlayer w2 = table2.playGame();
            System.out.println("Партия 1: победил " + w1.getName());
            System.out.println("Партия 2: победил " + w2.getName());
            w1.increaseSkill(2);
            w2.increaseSkill(2);
            table1.addPlayer(child2);
        } catch (ChessRuleException e) {
            System.out.println(e.getMessage());
        }
        table1.removePlayer(master1); table1.removePlayer(child1);
        table2.removePlayer(master2); table2.removePlayer(child2);

        try {
            city.getCell(new Position(9, 9));
        } catch (InvalidCoordinateException e) {
            System.out.println(e.getMessage());
        }

        city.move(spectator, target.getPosition());
        System.out.println("Зритель пришёл смотреть партии: " + spectator);

        for (Flower f : target.getFlowers()) {
            f.bloom();
            System.out.println(f);
        }

        for (Inhabitant h : target.getVisitors()) {
            h.doActivity();
            System.out.println(h);
        }
        System.out.println(target);
        System.out.println(city);
    }
}