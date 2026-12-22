package com.company.ps.dto;

import lombok.Builder;

@Builder
public record PersonDto(int id, String firstName, String lastName, int departmentId) {
}
