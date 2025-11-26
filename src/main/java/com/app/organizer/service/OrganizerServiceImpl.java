package com.app.organizer.service;


import com.app.organizer.dto.OrganizerRequest;
import com.app.organizer.dto.OrganizerResponse;
import com.app.organizer.entity.Organizer;
import com.app.organizer.exception.DuplicateException;
import com.app.organizer.exception.ResourceNotFoundException;
import com.app.organizer.repositories.OrganizerRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizerServiceImpl implements OrganizerService {

    private final OrganizerRepository repo;

    @Override
    public OrganizerResponse createOrganizer(OrganizerRequest req) {

        if (repo.existsByEmail(req.email())) {
            throw new DuplicateException("Email already exists");
        }

        Organizer o = new Organizer();
        o.setName(req.name());
        o.setEmail(req.email());
        o.setPhone(req.phone());
        o.setBusinessType(req.businessType());
        o.setStatus(Organizer.Status.ACTIVE);

        long count = repo.count() + 1;
        o.setOrganizerCode(String.format("ORG%05d", count));

        return OrganizerResponse.from(repo.save(o));
    }

    @Override
    public OrganizerResponse getOrganizer(Long id) {
        Organizer o = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found"));

        return OrganizerResponse.from(o);
    }

    @Override
    public Page<OrganizerResponse> search(String q, int page, int size) {

        List<Organizer> list =
                repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(q, q, q);

        List<OrganizerResponse> data = list.stream()
                .map(OrganizerResponse::from)
                .toList();

        return new PageImpl<>(data, PageRequest.of(page, size), data.size());
    }
}

