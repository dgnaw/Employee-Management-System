package com.test.GUI.service;

import com.test.GUI.entity.Position;

import java.util.List;

public interface PositionService {
    List<Position> getAllPositions();
    Position getPositionById(Long id);
    void savePosition(Position position);
    void deletePositionById(Long id);
}
