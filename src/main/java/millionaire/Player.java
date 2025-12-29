package millionaire;

public class Player {

    private int money;
    private int safeMoney;
    private boolean usedFiftyFifty;
    private boolean usedAudience;
    private boolean usedMistake;
    private boolean mistakeActive;


    public Player(int money, int safeMoney, boolean usedFiftyFifty, boolean usedAudience, boolean usedMistake, boolean mistakeActive) {
        this.money = money;
        this.safeMoney = safeMoney;
        this.usedFiftyFifty = usedFiftyFifty;
        this.usedAudience = usedAudience;
        this.usedMistake = usedMistake;
        this.mistakeActive = mistakeActive;
    }

    public int getMoney() { // возвращает текущий выигрыш
        return money;
    }

    public void setMoney(int money) { // устанавливает текущий выигрыш
        this.money = money;
    }

    public void addMoney(int amount) { // прибавляет сумму к текущему выигрышу
        this.money += amount;
    }

    public int getSafeMoney() { // возвращает несгораемую сумму
        return safeMoney;
    }

    public void setSafeMoney(int safeMoney) { // устанавливает несгораемую сумму
        this.safeMoney = safeMoney;
    }

    public void resetMoney() { // сбрасывает выигрыш игрока на 0 при проигрыше
        this.money = 0;
    }


    public boolean isUsedFiftyFifty() { // проверяет, использовал ли игрок 50/50
        return usedFiftyFifty;
    }

    public void setUsedFiftyFifty(boolean usedFiftyFifty) { // устанавливает флаг использования 50/50
        this.usedFiftyFifty = usedFiftyFifty;
    }

    public boolean isUsedAudience() { // проверяет, использовал ли игрок подсказку "помощь зала"
        return usedAudience;
    }

    public void setUsedAudience(boolean usedAudience) { // устанавливает флаг использования подсказки "помощь зала"
        this.usedAudience = usedAudience;
    }

    public boolean isUsedMistake() { // проверяет, использовал ли игрок подсказку "право на ошибку"
        return usedMistake;
    }

    public void setUsedMistake(boolean usedMistake) { // устанавливает флаг использования подсказки "право на ошибку"
        this.usedMistake = usedMistake;
    }

    public boolean isMistakeActive() { // проверяет, активен ли второй шанс
        return mistakeActive;
    }

    public void setMistakeActive(boolean mistakeActive) { // устанавливает активность второго шанса
        this.mistakeActive = mistakeActive;
    }
}



//В Player ничего не выводится, просто тут мы храним данные игрока.
//Мы храним:

// money — текущий выигрыш
// safeMoney — несгораемая сумма

// флаги подсказок:
// использована ли 50/50
// использована ли помощь зала
// использовано ли право на ошибку
// mistakeActive — активен ли второй шанс

//
// Когда игрок отвечает правильно → addMoney
// Когда доходит до несгораемого вопроса → setSafeMoney
// Когда используется подсказка → ставится соответствующий boolean
// При проигрыше → либо money = 0, либо money = safeMoney
// Player — это память игрока, а не логика игры.
