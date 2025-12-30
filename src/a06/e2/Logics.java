package a06.e2;

import java.util.Optional;

public interface Logics {

    // SOLUZIONE MIGLIORE: enum State con 3 stati: FIRST_CLICK, SECOND_WITH_MATCH, SECOND_WITHOUT_MATCH
    // select ritorna un State

    int getValue(Position pos);

    Optional<Pair<Position, Position>> select(Position pos);

    boolean areMatching(Position p1, Position p2);

    boolean isFinished();

}
