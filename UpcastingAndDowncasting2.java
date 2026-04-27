class Character{
    private String name;

    public Character(String name){
        this.name = name;
    }

    public void attack(){
        System.out.println("Character attacks");
    }

    public void show(){
        System.out.println("Character: " + this.name);
    }
}

class Warrior extends Character{

    public Warrior(String name){
        super(name);
    }

    @Override
    public void attack() {
        System.out.println("Warrior attacks with sword");
    }

    public void defend(){
        System.out.println("Warrior defends");
    }
}

class Mage extends Character{

    public Mage(String name){
        super(name);
    }

    @Override
    public void attack() {
        System.out.println("Mage attacks with magic");
    }

    public void castSpell(){
        System.out.println("Mage casts spell");
    }
}

public class UpcastingAndDowncasting2 {
    public static void main(String[] args) {
        Character c1 = new Warrior("Thor");
        Character c2 = new Mage("Merlin");

        c1.attack();
        c2.attack();

        ((Warrior) c1).defend();   
        ((Mage) c2).castSpell();  
    }
}
