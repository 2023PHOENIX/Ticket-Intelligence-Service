package com.curiousproductengineer.ticket.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreationalTicketRequest(
        @NotBlank(message = "Title must not be blank")
        @Size(max=100,message = "title must be under 100 characters")
        String title,
        @NotBlank(message = "Description must not be blank")
        String description) {
}
