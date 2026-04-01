package com.github.queueflow.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class NextInRoomDto {
    @JsonProperty("creator_id")
    String creatorId;
}
