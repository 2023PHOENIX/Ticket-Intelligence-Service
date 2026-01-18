package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Category;
import com.curiousproductengineer.ticket.domain.model.Priority;

public record ClassificationResult (Category category, Priority priority, double confidence, boolean aiGenerated){
}
