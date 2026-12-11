package com.example.contactform;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @PostMapping
    public ResponseEntity<ApiResponse> submitContact(@Valid @RequestBody ContactRequest request) {
        System.out.println("\n========== NEW CONTACT MESSAGE ==========");
        System.out.println("Name:    " + request.name());
        System.out.println("Email:   " + request.email());
        System.out.println("Message: " + request.message());
        System.out.println("=========================================\n");

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Thank you! Your message has been received."));
    }

    public record ContactRequest(
            @NotBlank(message = "Name is required")
            @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
            String name,

            @NotBlank(message = "Email is required")
            @Email(message = "Please provide a valid email address")
            @Size(max = 150, message = "Email must not exceed 150 characters")
            String email,

            @NotBlank(message = "Message is required")
            @Size(min = 5, max = 2000, message = "Message must be between 5 and 2000 characters")
            String message
    ) {}

    public record ApiResponse(String message) {}
}
