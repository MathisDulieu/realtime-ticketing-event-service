package com.mathisdulieu.ticketing.event;

import lombok.Builder;

@Builder
public record EventRequest(
    String name,
    String description
) {
}
