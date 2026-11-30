package ss.week3.types;

public class Guitar implements Instrument {
    @Override
    public String play() {
        return "strum";
    }

    public String playTwice() {
        return play() + " " + play();
    }

    public String tune() {
        return "tuned";
    }
}
