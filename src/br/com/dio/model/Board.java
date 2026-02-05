package br.com.dio.model;

import java.util.Collection;
import java.util.List;

import static br.com.dio.model.GameStatus.*;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class Board {
    private final List<List<Space>> spaces;

    public Board(final List<List<Space>> spaces) {
        this.spaces = spaces;
    }

    public List<List<Space>> getSpaces() {
        return spaces;
    }

    public GameStatus getStatus() {
        if(spaces.stream()
                 .flatMap(Collection::stream)
                 .noneMatch(s -> !s.isFixed() && nonNull(s.getActual()))) {
            return NOT_STARTED;
        }
        return spaces.stream()
                     .flatMap(Collection::stream)
                     .anyMatch(s -> isNull(s.getActual()))
                ? INCOMPLETE
                : COMPLETE;
    }

    public boolean hasErrors() {
        if(getStatus() == NOT_STARTED) return false;
        return spaces.stream()
                     .flatMap(Collection::stream)
                     .anyMatch(s -> nonNull(s.getActual()) && s.getActual().equals(s.getExpected()));
    }

    public boolean changeValue(final int column, final int row, final Integer value) {
        var space = spaces.get(column).get(row);
        if(space.isFixed()) return false;
        space.setActual(value);
        return true;
    }

    public boolean clearValue(final int column, final int row) {
        var space = spaces.get(column).get(row);
        if(space.isFixed()) return false;
        space.clearSpace();
        return true;
    }

    public void reset() {
        spaces.forEach(column -> column.forEach(Space::clearSpace));
    }

    public boolean gameIsFinished() {
        return !hasErrors() && getStatus() == COMPLETE;
    }
}