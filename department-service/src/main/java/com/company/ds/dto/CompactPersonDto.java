package com.company.ds.dto;

import lombok.Builder;

@Builder
public record CompactPersonDto(int id, String firstName, String lastName) {

}
