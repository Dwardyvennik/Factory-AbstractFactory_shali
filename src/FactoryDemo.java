public class FactoryDemo {
    public static void main(String[] args) {
        Character warrior = CharacterFactory.createCharacter("warrior");
        warrior.attack();

        Character mage = CharacterFactory.createCharacter("mage");
        mage.attack();
    }
}