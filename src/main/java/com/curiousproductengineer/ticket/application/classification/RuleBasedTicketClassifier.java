package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.application.classification.ClassificationResult;
import com.curiousproductengineer.ticket.application.classification.TicketClassifier;
import com.curiousproductengineer.ticket.domain.model.Category;
import com.curiousproductengineer.ticket.domain.model.Priority;
import com.curiousproductengineer.ticket.domain.model.Ticket;
import org.springframework.stereotype.Component;

@Component
public class RuleBasedTicketClassifier implements TicketClassifier {

    @Override
    public ClassificationResult classify(Ticket ticket) {

        String text = (ticket.getTitle() + " " + ticket.getDescription())
                .toLowerCase();

        if (containsAny(text, "payment", "refund", "charged", "debit")) {
            return new ClassificationResult(
                    Category.PAYMENT,
                    Priority.HIGH,
                    1.0,
                    false
            );
        }

        if (containsAny(text, "login", "signup", "authentication", "password")) {
            return new ClassificationResult(
                    Category.ACCOUNT,
                    Priority.MEDIUM,
                    1.0,
                    false
            );
        }

        if (containsAny(text, "bug", "error", "exception", "crash")) {
            return new ClassificationResult(
                    Category.BUG,
                    Priority.HIGH,
                    1.0,
                    false
            );
        }

        return new ClassificationResult(
                Category.OTHER,
                Priority.LOW,
                1.0,
                false
        );
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

}
