package study.kireeva.autotesting.task1;


public class Cat extends Animal {

    private boolean isFull = false;
    private int Bellyful;

    public Cat(String name) {
        super(name);
    }

    public int getBellyful() {
        return Bellyful;
    }

    public void setBellyful(int bellyful) {
        Bellyful = bellyful;
    }

    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(getName() + " пробежал " + distance + " м.");
        } else {
            System.out.println(getName() + " не может пробежать " + distance + " м,больше 200 м.");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(getName() + " не умеет плавать");
    }

    public void eat(Bowl bowl) {
        if (isFull) {
            System.out.println(getName() + " сыт");
        } else {
            try {
                bowl.subtractFood(getBellyful());
            } catch (Exception e) {
                System.out.println(getName() +" мало еды в миске");
                return;
            }
            isFull = true;
            System.out.println(getName() + " поел и теперь сыт");
        }


    }

    public boolean isFull() {
        return isFull;
    }

}
