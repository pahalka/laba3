import interfaces.ChessPlayer;
import java.util.Random;

public final class Child extends Inhabitant implements ChessPlayer {
    private int skillLevel;

    public Child(String name, Position pos, boolean isMale, int skill) {
        super(name, pos, isMale);
        skillLevel = ChessPlayer.normalizeSkill(skill);
    }

    @Override public int getSkillLevel() { return skillLevel; }
    @Override public void increaseSkill(int delta) { skillLevel = Math.min(100, skillLevel + delta); }
    @Override public void doActivity() { increaseSkill(2 + new Random().nextInt(3)); }
    @Override public String toString() { return super.toString() + ", уровень игры: " + skillLevel; }
}