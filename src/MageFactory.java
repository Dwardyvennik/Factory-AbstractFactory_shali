class Mage implements Hero {
    @Override
    public void specialMove() {
        System.out.println("Mage unleashes a lightning storm!");
    }
}

class Staff implements weapon {
    @Override
    public void use() {
        System.out.println("Casting with a magic staff!");
    }
}

// Concrete factory for Mage
public class MageFactory implements CharacterFactory {
    @Override
    public Hero createHero() {
        return new Mage();
    }

    @Override
    public weapon createWeapon() {
        return new Staff();
    }
}