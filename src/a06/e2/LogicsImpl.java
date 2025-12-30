package a06.e2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

public class LogicsImpl implements Logics {

    private final Map<Position, Integer> board = new HashMap<>();
    private final Set<Position> hiddenCells = new HashSet<>();
    private Queue<Position> selectedCells = new LinkedList<>();

    public LogicsImpl(int size) {
        final Random rand = new Random();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                this.board.put(new Position(i, j), rand.nextInt(1, 7));
                this.hiddenCells.add(new Position(i, j));
            }
        }
    }

    @Override
    public int getValue(Position pos) {
        return this.board.get(pos);
    }

    @Override
    public Optional<Pair<Position, Position>> select(Position pos) {
        Optional<Pair<Position, Position>> returnValue;
        if (selectedCells.size() == 1) {
            if (board.get(selectedCells.peek()).intValue() == board.get(pos).intValue()) {
                this.hiddenCells.remove(selectedCells.peek());
                this.hiddenCells.remove(pos);
                return Optional.of(new Pair<>(selectedCells.remove(), pos));
            }
        }
        if (selectedCells.size() == 2) {
            returnValue = Optional.of(new Pair<>(selectedCells.remove(), selectedCells.remove()));
        } else {
            returnValue = Optional.empty();
        }
        selectedCells.add(pos);
        return returnValue;
    }

    @Override
    public boolean isFinished() {
        return this.hiddenCells.stream()
                .map(pos -> this.board.get(pos))
                .distinct()
                .count() == this.hiddenCells.size();
    }

    @Override
    public boolean areMatching(Position p1, Position p2) {
        return this.getValue(p1) == this.getValue(p2);
    }

}
