package droid;

import java.util.Random;

public class Droid {
    public String Name;
    private int Health;
    private int Damage;
    private int medKitUses = 3; // Кількість можливих використань медичного дроїда


    public Droid(String Name, int Health, int Damage) {
        this.Name = Name;
        this.Health = Health;
        this.Damage = Damage;
    }
    public String getName() {
        return Name;
    }
    public int getHealth() {
        return Health;
    }
    public void setHealth(int health) {
        this.Health = health;
    }
    public int getDamage() {
        return Damage;
    }
    public void setDamage(int damage) {
        this.Damage = damage;
    }
    // Метод для атаки іншого дроїда
    public void attack(Droid target) {
        int damageDealt = this.Damage;
        target.takeDamage(damageDealt);
        System.out.println(this.Name + " АТАКУЄ " + target.getName() + " і завдає " + damageDealt + " шкоди");
    }
    // Метод для прийому пошкоджень
    public void takeDamage(int damage) {
        if (damage > 0) {
            this.Health -= damage;
            if (this.Health < 0) {
                this.Health = 0;
                System.out.println("\n ! Бій наближається до кінця ! ");
            }
        }
    }

    // Клас для бойового дроїда
    public static class BattleDroid extends Droid {
        public BattleDroid(String name, int health, int damage) {
            super(name, health, damage);
        }
    }

    // Клас для медичного дроїда
    public static class MedicalDroid extends Droid {
        private int healingPower;
        private int medKitUses = 3; // Кількість можливих використань медичного дроїда
        public MedicalDroid(String name, int health, int damage, int healingPower) {
            super(name, health, damage);
            this.healingPower = healingPower;
        }
        // Метод для відновлення здоров'я дроїдові
        public void heal(Droid target) {
            if (medKitUses > 0) {
                int healthRestored = this.healingPower;
                target.setHealth(target.getHealth() + healthRestored);
                System.out.println(this.getName() + " ЗЦІЛЮЄ " + target.getName() + " на " + healthRestored );
                medKitUses--;
            } else {
                System.out.println(this.getName() + " не має більше аптечок! ");
            }
        }
    }

    // Клас для захисного дроїда
    public static class DefenseDroid extends Droid {
        private int armor;
        public DefenseDroid(String name, int health, int damage, int armor) {
            super(name, health, damage);
            this.armor = armor;
        }
        // Метод для захисту від атаки
        public void defend(Droid target) {
            int damageReduction = this.armor;
            target.takeDamage(damageReduction);
            System.out.println(this.getName() + " ЗАХИЩАЄ " + target.getName() + " зменшує шкоду на " + damageReduction + ".");
        }
    }

    // Клас для шпигуна
    public static class SpyDroid extends Droid {
        private int accuracy;

        public SpyDroid(String name, int health, int damage, int accuracy) {
            super(name, health, damage);
            this.accuracy = accuracy;
        }

        // Метод для розвідки ворожих позицій
        public void spy(Droid target) {
            int chance = new Random().nextInt(100);
            if (chance < this.accuracy) {
                System.out.println(this.getName() + " ШПИГУЄ ЗА " + target.getName() + " і збирає інформацію.");
            } else {
                System.out.println(this.getName() + " не вдалося зібрати інформацію про " + target.getName());
            }
        }
    }

}
