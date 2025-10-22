import java.util.*;

interface RangedAttack {
    void rangedAttack();
}

interface MagicCast {
    void castSpell();
}

abstract class Character {
    protected String name;
    protected int hp;
    protected int baseDamage;
    
    public Character(String name, int hp, int baseDamage) {
        this.name = name;
        this.hp = hp;
        this.baseDamage = baseDamage;
    }
    
    public abstract void attack();
    
    @Override
    public String toString() {
        return name + " (" + this.getClass().getSimpleName() + ")";
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getBaseDamage() { return baseDamage; }
}

class Warrior extends Character {
    public Warrior(String name, int hp, int baseDamage) {
        super(name, hp, baseDamage);
    }
    
    @Override
    public void attack() {
        System.out.println(name + " (Warrior) attacks with a sword!");
    }
    
    public void meleeAttack() {
        System.out.println(name + " performs a powerful melee attack!");
    }
}

class Archer extends Character implements RangedAttack {
    public Archer(String name, int hp, int baseDamage) {
        super(name, hp, baseDamage);
    }
    
    @Override
    public void attack() {
        rangedAttack();
    }
    
    @Override
    public void rangedAttack() {
        System.out.println(name + " (Archer) shoots an arrow!");
    }
}

class Mage extends Character implements MagicCast {
    public Mage(String name, int hp, int baseDamage) {
        super(name, hp, baseDamage);
    }
    
    @Override
    public void attack() {
        castSpell();
    }
    
    @Override
    public void castSpell() {
        System.out.println(name + " (Mage) casts a fireball!");
    }
}

class ArcaneArcher extends Character implements RangedAttack, MagicCast {
    public ArcaneArcher(String name, int hp, int baseDamage) {
        super(name, hp, baseDamage);
    }
    
    @Override
    public void attack() {
        rangedAttack();
        castSpell();
    }
    
    @Override
    public void rangedAttack() {
        System.out.println(name + " (ArcaneArcher) shoots an arrow!");
    }
    
    @Override
    public void castSpell() {
        System.out.println(name + " also casts a magic spell!");
    }
}

public class SimpleRPG {
    public static void main(String[] args) {

        List<Character> characters = new ArrayList<>();
        
        characters.add(new Warrior("Arthur", 150, 25));
        characters.add(new Archer("Legolas", 100, 20));
        characters.add(new Mage("Gandalf", 80, 30));
        characters.add(new ArcaneArcher("Sylvanas", 120, 22));

        System.out.println("=== SIMPLE RPG BATTLE ===");
        for (Character character : characters) {
            character.attack();
        }

        System.out.println("\n=== SPECIAL ABILITIES ===");
        
        Warrior warrior = (Warrior) characters.get(0);
        warrior.meleeAttack();
        
        for (Character character : characters) {
            if (character instanceof RangedAttack) {
                System.out.print(character.getName() + " can perform ranged attack: ");
                ((RangedAttack) character).rangedAttack();
            }
            
            if (character instanceof MagicCast) {
                System.out.print(character.getName() + " can cast spells: ");
                ((MagicCast) character).castSpell();
            }
        }
    }
}