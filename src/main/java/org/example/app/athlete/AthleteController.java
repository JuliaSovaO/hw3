package org.example.app.athlete;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/athletes")
public class AthleteController {

    @Autowired
    private AthleteRepository athleteRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("athletes", athleteRepository.findAll());
        return "athlete/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("athlete", new Athlete());
        return "athlete/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Athlete athlete) {
        athleteRepository.save(athlete);
        return "redirect:/athletes";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Athlete a = athleteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid ID: " + id));
        model.addAttribute("athlete", a);
        return "athlete/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute Athlete a) {
        a.setAthleteID(id);
        athleteRepository.save(a);
        return "redirect:/athletes";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        athleteRepository.deleteById(id);
        return "redirect:/athletes";
    }

    @GetMapping("/report")
    public String report(Model model) {
        model.addAttribute("athletes", athleteRepository.findAll());
        return "athlete/report";
    }
}