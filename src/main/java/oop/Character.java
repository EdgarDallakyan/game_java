package oop;

public abstract class Character {

    public String name;
    public int mana;
    public int rightHandAttack;
    public int leftHandAttack;
    public int rightLegAttack;
    public int leftLegAttack;
    public int superAttack;
    public int xp;

    public Character(String name, int mana, int rightHandAttack, int leftHandAttack, int rightLegAttack, int leftLegAttack, int superAttack, int xp) {
        this.name = name;
        this.mana = mana;
        this.rightHandAttack = rightHandAttack;
        this.leftHandAttack = leftHandAttack;
        this.rightLegAttack = rightLegAttack;
        this.leftLegAttack = leftLegAttack;
        this.superAttack = superAttack;
        this.xp = xp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getRightHandAttack() {
        return rightHandAttack;
    }

    public void setRightHandAttack(int rightHandAttack) {
        this.rightHandAttack = rightHandAttack;
    }

    public int getLeftHandAttack() {
        return leftHandAttack;
    }

    public void setLeftHandAttack(int leftHandAttack) {
        this.leftHandAttack = leftHandAttack;
    }

    public int getRightLegAttack() {
        return rightLegAttack;
    }

    public void setRightLegAttack(int rightLegAttack) {
        this.rightLegAttack = rightLegAttack;
    }

    public int getLeftLegAttack() {
        return leftLegAttack;
    }

    public void setLeftLegAttack(int leftLegAttack) {
        this.leftLegAttack = leftLegAttack;
    }

    public int getSuperAttack() {
        return superAttack;
    }

    public void setSuperAttack(int superAttack) {
        this.superAttack = superAttack;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public abstract void attack(Character target, int kickType, boolean targetBlocks);
    public abstract void superAttack(Character target);
}
