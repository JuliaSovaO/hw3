package org.example.app.report;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/event-results")
    public String eventResultsForm(Model model) {
        model.addAttribute("events", reportService.getEventList());
        return "report/event-results";
    }

    @GetMapping("/event-results/view")
    public String eventResultsView(@RequestParam String eventCode, Model model) {
        model.addAttribute("results", reportService.getEventResults(eventCode));
        model.addAttribute("eventCode", eventCode);
        return "report/event-results-view";
    }

    @GetMapping("/medal-table")
    public String medalTable(Model model) {
        List<Map<String, Object>> medals = reportService.getMedalTable();
        model.addAttribute("medals", medals);
        return "report/medal-table";
    }

    @GetMapping("/athlete-performance")
    public String athletePerformanceForm(Model model) {
        model.addAttribute("athletes", reportService.getAthleteList());
        return "report/athlete-performance";
    }

    @GetMapping("/athlete-performance/view")
    public String athletePerformanceView(@RequestParam Integer athleteID, Model model) {
        List<Map<String, Object>> results = reportService.getAthletePerformance(athleteID);
        model.addAttribute("results", results);
        model.addAttribute("athleteName", results.isEmpty() ? "Unknown" :
                results.get(0).get("athleteFirstName") + " " + results.get(0).get("athleteLastName"));
        return "report/athlete-performance-view";
    }
}