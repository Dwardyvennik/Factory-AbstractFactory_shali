public class AbstractFactoryDemo {
    public static void main(String[] args) {
        CharacterFactory factory;

        // also for warrior
        String choice = "warrior";
        if (choice.equalsIgnoreCase("warrior")) {
            factory = new WarriorFactory();
        } else {
            factory = new MageFactory();
        }

        Hero hero = factory.createHero();
        weapon weapon = factory.createWeapon();
        hero.specialMove();
        weapon.use();
    }
}