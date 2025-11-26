package com.app.organizer.service;



import com.app.organizer.dto.OrganizerRequest;
import com.app.organizer.dto.OrganizerResponse;
import org.springframework.data.domain.Page;

public interface OrganizerService {
    OrganizerResponse createOrganizer(OrganizerRequest request);
    OrganizerResponse getOrganizer(Long id);
    Page<OrganizerResponse> search(String q, int page, int size);
}
