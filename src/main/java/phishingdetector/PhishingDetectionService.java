package phishingdetector;

import org.springframework.stereotype.Service;
import java.util.Locale;

@Service
public class PhishingDetectionService {

    public String analyzeEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return "Please enter an email to analyze.";
        }

        String text = email.toLowerCase(Locale.ROOT);

        int riskScore = 0;

        if (text.contains("urgent")) {
            riskScore += 20;
        }

        if (text.contains("verify your account")) {
            riskScore += 25;
        }

        if (text.contains("click here")) {
            riskScore += 15;
        }

        if (text.contains("password")) {
            riskScore += 15;
        }

        if (text.contains("won a prize")) {
            riskScore += 25;
        }

        if (riskScore > 100) {
            riskScore = 100;
        }

        if (riskScore >= 50) {
            return "PHISHING - Risk Score: " + riskScore + "/100";
        } else if (riskScore >= 25) {
            return "SUSPICIOUS - Risk Score: " + riskScore + "/100";
        } else {
            return "LIKELY SAFE - Risk Score: " + riskScore + "/100";
        }
    }
}