package com.test.GUI.controller;

import com.test.GUI.entity.Position;
import com.test.GUI.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Service
@RequestMapping("/positions")
public class PositionController {

    @Autowired
    private PositionService positionService;

    @GetMapping
    public String positions(Model model) {
        model.addAttribute("positions", positionService.getAllPositions());
        return "list-positions";
    }

    @GetMapping("/add")
    public String addPosition(Model model) {
        model.addAttribute("position", new Position());
        return "add-position-form";
    }

    @PostMapping("/save")
    public String savePosition(@ModelAttribute("position") Position position) {
        positionService.savePosition(position);
        return "redirect:/positions";
    }

    @GetMapping("/delete/{id}")
    public String deletePosition(@PathVariable Long id) {
        positionService.deletePositionById(id);
        return "redirect:/positions";
    }
}
