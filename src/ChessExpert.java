import java.util.Random;

public final class ChessExpert extends Inhabitant implements Lecturer{

    public ChessExpert(String name, Position pos, boolean isMale, int skill){
        super(name, pos, isMale, skill);
    }

    @Override
    public void doActivity(){
        increaseSkill(1 + new Random().nextInt(2));
        
    }

    @Override
    public void giveLecture(Child[] audience) {
        int bonus = 1 + getSkillLevel() / 20;
        for (Child child : audience) {
            child.increaseSkill(bonus);
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", одежда: " + (isMale() ? "клетчатый костюм" : "платьице с фигурками");
    }
}
