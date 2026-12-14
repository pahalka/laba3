import java.util.Objects;

public abstract class Inhabitant {
    private String name;
    private Position position;
    private boolean isMale;
    private int skillLevel;

    public Inhabitant(String name, Position pos, boolean isMale, int skill){
        this.name = name;
        position = pos;
        this.isMale = isMale;
        skillLevel = skill >= 1 && skill <= 100 ? skill: 25;
    }

    public String getName(){ return name;}
    public Position getPosition(){return position;}
    public boolean isMale(){return isMale;}
    public int getSkillLevel() {return skillLevel;}

    public void goTo(Position pos){
        position = pos;
    }
    public void increaseSkill(int i){
        skillLevel = skillLevel + i <= 100?skillLevel + i: 100;
    }

    public abstract void doActivity();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inhabitant other = (Inhabitant) o;
        return Objects.equals(name, other.name) && Objects.equals(isMale, other.isMale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, isMale);
    }

    @Override
    public String toString() {
        return (isMale ? "Мужчина " : "Женщина ") + name + " на " + position + ", уровень игры: " + skillLevel;
    }
}
