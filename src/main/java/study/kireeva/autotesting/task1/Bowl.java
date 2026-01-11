package study.kireeva.autotesting.task1;

public class Bowl {
    private int fullness;

    public Bowl(int fullness) {
        this.fullness = Math.max(0, fullness);
    }

    public int getFullness() {
        return fullness;
    }

    public void addFood(int food) {
        this.fullness += food;
    }

    public void subtractFood(int food) {
        if (this.fullness - food < 0) {
            throw new RuntimeException("Не достаточно еды");
        }
        this.fullness -= food;
    }


}
