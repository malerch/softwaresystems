package ss.week3.nim.players;

import ss.week3.nim.NimMatch;
import ss.week3.nim.NimPlayer;

/**
 * Lets computer players play many games of Nim against each other.
 */
public class Tournament {
    /** The number of games each pair of players plays. */
    public static final int GAMES = 100;
    /**
     * Lets every pair of players play GAMES games of Nim against each
     * other, each with a random number of matches from 10 to 30. The two
     * players of a pair take turns to begin.
     * @param players the players
     */
    public static void playAll(NimPlayer[] players) {
        for (int i = 0; i < players.length; i++) {
            for (int j = i + 1; j < players.length; j++) {
                for (int game = 0; game < GAMES; game++) {
                    // 10 to 30 matches
                    int pile = 10 + (int) (Math.random() * 21);
                    NimPlayer first = players[i];
                    NimPlayer second = players[j];
                    if (game % 2 == 1) { // take turns to begin
                        first = players[j];
                        second = players[i];
                    }
                    new NimMatch(first, second, pile).play(false);
                }
            }
        }
    }

    /**
     * Plays the tournament and prints the number of wins of each player.
     * @param args not used
     */
    public static void main(String[] args) {
        RandomPlayer randy = new RandomPlayer("randy");
        GreedyPlayer greedo = new GreedyPlayer("greedo");
        SmartPlayer smartie = new SmartPlayer("smartie");
        NimPlayer[] players = new NimPlayer[] {randy, greedo, smartie};
        playAll(players);
        for (NimPlayer player : players) {
            System.out.println(String.format("%-20s %4d", player, player.getWins()));
        }
    }
}
