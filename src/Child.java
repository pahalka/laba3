import java.util.Random;

public final class Child extends Inhabitant{

    public Child(String name, Position pos, boolean isMale, int skill){
        super(name, pos, isMale, skill);
    }

    @Override
    public void doActivity(){
        increaseSkill(2 + new Random().nextInt(3));
    }
}
