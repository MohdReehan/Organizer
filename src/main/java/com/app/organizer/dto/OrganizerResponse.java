package com.app.organizer.dto;


import com.app.organizer.entity.Organizer;

public record OrganizerResponse(
        Long id,
        String organizerCode,
        String name,
        String email,
        String phone,
        String businessType,
        String status
) {
    public static OrganizerResponse from(Organizer o) {
        return new OrganizerResponse(
                o.getId(),
                o.getOrganizerCode(),
                o.getName(),
                o.getEmail(),
                o.getPhone(),
                o.getBusinessType(),
                o.getStatus().name()
        );
    }
}

