package com.github.queueflow.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateRoomDto {
    @JsonProperty("creator_id")
    String creatorId;

    @JsonProperty("creator_name")
    String creatorName;

    @JsonProperty("name")
    String name;
}
