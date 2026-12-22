import interfaces.ChessPlayer;
import interfaces.Lecturer;
import java.util.Random;

public final class ChessExpert extends Inhabitant implements ChessPlayer, Lecturer {
    private int skillLevel;

    public ChessExpert(String name, Position pos, boolean isMale, int skill) {
        super(name, pos, isMale);
        skillLevel = ChessPlayer.normalizeSkill(skill);
    }

    @Override public int getSkillLevel() { return skillLevel; }
    @Override public void increaseSkill(int delta) { skillLevel = Math.min(100, skillLevel + delta); }
    @Override public void doActivity() { increaseSkill(1 + new Random().nextInt(2)); }

    @Override
    public void giveLecture(ChessPlayer[] audience) {
        int bonus = 1 + getSkillLevel() / 20;
        for (ChessPlayer player : audience) player.increaseSkill(bonus);
    }

    @Override
    public String toString() {
        return super.toString() + ", уровень игры: " + skillLevel
                + ", одежда: " + (isMale() ? "клетчатый костюм" : "платьице с фигурками");
    }
}