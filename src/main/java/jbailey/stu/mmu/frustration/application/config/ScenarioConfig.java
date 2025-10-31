package jbailey.stu.mmu.frustration.application.config;

import java.util.List;


public class ScenarioConfig {
    private BoardConfig board;
    private DiceConfig dice;
    private List<String> players;
    private boolean hitsEnabled;
    private boolean overshootEnabled;


    public BoardConfig getBoard() { return board; }
    public void setBoard(BoardConfig board) { this.board = board; }

    public DiceConfig getDice() { return dice; }
    public void setDice(DiceConfig dice) { this.dice = dice; }

    public List<String> getPlayers() { return players; }
    public void setPlayers(List<String> players) { this.players = players; }
}
