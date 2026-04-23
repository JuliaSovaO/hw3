package org.example.app.result;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/results")
public class ResultController {

    @Autowired
    private ResultRepository resultRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("results", resultRepository.findAll());
        return "result/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("result", new Result());
        return "result/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Result result) {
        resultRepository.save(result);
        return "redirect:/results";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Result r = resultRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid ID: " + id));
        model.addAttribute("result", r);
        return "result/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute Result r) {
        r.setResultID(id);
        resultRepository.save(r);
        return "redirect:/results";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        resultRepository.deleteById(id);
        return "redirect:/results";
    }
}