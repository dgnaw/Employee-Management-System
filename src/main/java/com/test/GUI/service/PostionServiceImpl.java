package com.test.GUI.service;

import com.test.GUI.entity.Position;
import com.test.GUI.repository.PositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostionServiceImpl implements PositionService{

    @Autowired
    private PositionRepository positionRepository;

    @Override
    public List<Position> getAllPositions() {
        return positionRepository.findAll();
    }

    @Override
    public Position getPositionById(Long id){
        return positionRepository.findById(id).orElse(null);
    }

    @Override
    public void savePosition(Position position){
        positionRepository.save(position);
    }

    @Override
    public void deletePositionById(Long id){
        positionRepository.deleteById(id);
    }
}
