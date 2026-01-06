package combate;

public class Champion {

    private String name;
    private int life;
    private int attack;
    private int armor;

    public Champion(String name, int life, int attack, int armor) {
        this.name = name;
        this.life = life;
        this.attack = attack;
        this.armor = armor;
    }

    public void takeDamage(Champion other) {
        int damage = other.attack - this.armor;

      
        if (damage < 1) {
            damage = 1;
        }

        life -= damage;

        
        if (life < 0) {
            life = 0;
        }
    }

    public String status() {
        if (life == 0) {
            return name + " morreu";
        }
        return name + " - Vida: " + life;
    }

    public int getLife() {
        return life;
    }
}