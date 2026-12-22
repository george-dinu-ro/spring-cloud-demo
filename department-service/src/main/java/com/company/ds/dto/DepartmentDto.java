package com.company.ds.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Builder
@Getter
public class DepartmentDto {
    private final int id;

    private final String name;

    @JsonProperty("people")
    @Builder.Default
    private final List<CompactPersonDto> compactPeople = new ArrayList<>();

    public DepartmentDto(int id, String name, List<CompactPersonDto> compactPeople) {
        this.id = id;
        this.name = name;
        this.compactPeople = Objects.isNull(compactPeople) ? new ArrayList<>() : new ArrayList<>(compactPeople);
    }

}
