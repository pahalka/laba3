import enums.PieceColor;
import enums.PieceType;

import java.util.ArrayList;
import java.util.Objects;

public class Building {

    private Position position;
    private PieceType pieceType;
    private PieceColor pieceColor;
    private ArrayList<Inhabitant> residents;

    public Building(Position pos, PieceType type, PieceColor color, ArrayList<Inhabitant> inhabitants){
        position = pos;
        pieceType = type;
        pieceColor = color;
        residents = new ArrayList<>(inhabitants);
    }
    public Building(Position pos, PieceType type, PieceColor color, Inhabitant[] inhabitants){
        position = pos;
        pieceType = type;
        pieceColor = color;
        residents = new ArrayList<>();
        for(Inhabitant i:inhabitants){
            residents.add(i);
        }
    }


    public PieceType getPieceType(){
        return  pieceType;
    }
    public PieceColor getPieceColor(){
        return  pieceColor;
    }
    public ArrayList<Inhabitant> getResidents(){
        return residents;
    }
    public Position getPosition(){
        return position;
    }
    public void addResident(Inhabitant newResident){
        if (residents.contains(newResident)){ return;}
        residents.add(newResident);
    }
    public void removeResident(Inhabitant removableResident){
        if (residents.contains(removableResident)){
            residents.remove(removableResident);
        }
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Building other = (Building) o;
        return pieceType == other.pieceType
                && pieceColor == other.pieceColor
                && Objects.equals(position, other.position)
                && Objects.equals(residents, other.residents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position, pieceType, pieceColor, residents);
    }

    @Override
    public String toString() {
        return pieceColor + " " + pieceType + " на " + position + ", жильцов: " + residents.size();
    }
}
