package com.app.organizer.controller;



import com.app.organizer.dto.OrganizerRequest;
import com.app.organizer.dto.OrganizerResponse;
import com.app.organizer.service.OrganizerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizers")
@RequiredArgsConstructor
public class OrganizerController {

    private final OrganizerService service;

    @PostMapping
    public OrganizerResponse create(@Valid @RequestBody OrganizerRequest request) {
        return service.createOrganizer(request);
    }

    @GetMapping("/{id}")
    public OrganizerResponse get(@PathVariable Long id) {
        return service.getOrganizer(id);
    }

    @GetMapping("/search")
    public Page<OrganizerResponse> search(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return service.search(q, page, size);
    }
}

