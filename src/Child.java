import interfaces.ChessPlayer;

import java.util.Objects;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Child other = (Child) o;
        return super.equals(other) && Objects.equals(skillLevel, other.skillLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), skillLevel);
    }
}