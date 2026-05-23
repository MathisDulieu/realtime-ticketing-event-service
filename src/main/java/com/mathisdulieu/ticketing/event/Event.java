package com.mathisdulieu.ticketing.event;

import lombok.Builder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
@Document(collection = "events")
public record Event(
    @Id String id,
    String name,
    String description
) {
}
