package phishingdetector;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AnalysisController {

    private final PhishingDetectionService detectionService;

    public AnalysisController(
            PhishingDetectionService detectionService) {
        this.detectionService = detectionService;
    }

    @PostMapping("/analyze")
    public String analyzeEmail(
            @RequestParam(value = "emailContent", required = false)
            String emailContent,
            Model model) {

        String result = detectionService.analyzeEmail(emailContent);

        model.addAttribute("emailContent", emailContent);
        model.addAttribute("result", result);

        return "index";
    }
}