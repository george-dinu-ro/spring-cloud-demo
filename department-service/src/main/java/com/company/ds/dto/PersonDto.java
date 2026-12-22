package com.company.ds.dto;

import lombok.Builder;

@Builder
public record PersonDto(int id, String firstName, String lastName, int departmentId) {

    public CompactPersonDto toCompactPersonDto() {
        return new CompactPersonDto(this.id(), this.firstName(), this.lastName());
    }

}
