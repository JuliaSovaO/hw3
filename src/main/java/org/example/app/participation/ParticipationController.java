package org.example.app.participation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/participations")
public class ParticipationController {

    @Autowired
    private ParticipationRepository participationRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("participations", participationRepository.findAll());
        return "participation/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("participation", new Participation());
        return "participation/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Participation participation) {
        participationRepository.save(participation);
        return "redirect:/participations";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Participation p = participationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid ID: " + id));
        model.addAttribute("participation", p);
        return "participation/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute Participation p) {
        p.setParticipationID(id);
        participationRepository.save(p);
        return "redirect:/participations";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        participationRepository.deleteById(id);
        return "redirect:/participations";
    }
}