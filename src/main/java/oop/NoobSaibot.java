package oop;

public class NoobSaibot extends Character {

    public NoobSaibot(String name, int mana, int rightHandAttack, int leftHandAttack, int rightLegAttack, int leftLegAttack, int superAttack, int xp) {
        super(name, mana, rightHandAttack, leftHandAttack, rightLegAttack, leftLegAttack, superAttack, xp);
    }

    @Override
    public void attack(Character target, int typeKick, boolean block) {

        int damage = 0;

        if (typeKick == 0) {
            damage = rightHandAttack;
        } else if (typeKick == 1) {
            damage = leftHandAttack;
        } else if (typeKick == 2) {
            damage = rightLegAttack;
        } else if (typeKick == 3) {
            damage = leftLegAttack;
        } else {
            System.out.println(damage);
        }

        if (block){
            damage = damage / 2;
            System.out.println("\nУрон при блокировке уменьшился в 2 раза");
        }

        target.xp = target.xp - damage;

        if (target.xp < 0) {
            target.xp = 0;
        }

        System.out.println(name + " ударил на " + damage + ". У " + target.name + " осталось XP: " + target.xp);
    }


    @Override
    public void superAttack(Character target) {
        if (mana >= 80) {
            target.xp = target.xp - superAttack;
            if (target.xp < 0) {
                target.xp = 0;
            }
            mana = mana - 80;
            System.out.println(name + " использовал суперудар! У " + target.name + " осталось XP: " + target.xp);
        } else {
            System.out.println(name + " маны недостаточно!");
        }
    }
}

