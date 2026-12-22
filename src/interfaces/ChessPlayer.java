package interfaces;

import java.util.Random;

public interface ChessPlayer {
    int getSkillLevel();
    void increaseSkill(int delta);

    String getName();

    static int normalizeSkill(int skill) {
        return (skill >= 1 && skill <= 100) ? skill : 1 + new Random().nextInt(100);
    }
}