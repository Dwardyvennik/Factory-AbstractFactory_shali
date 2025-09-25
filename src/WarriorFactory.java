class Warrior implements Hero {
    @Override
    public void specialMove() {
        System.out.println("Warrior performs a shield bash!");
    }
}

class Sword implements weapon {
    @Override
    public void use() {
        System.out.println("Swinging a mighty sword!");
    }
}

public class WarriorFactory implements CharacterFactory {
    @Override
    public Hero createHero() {
        return new Warrior();
    }

    @Override
    public weapon createWeapon() {
        return new Sword();
    }
}