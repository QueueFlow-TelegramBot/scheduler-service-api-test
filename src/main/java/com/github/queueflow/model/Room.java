package com.github.queueflow.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

public class Room {
    @JsonProperty("room_id")
    @Getter
    String roomId;

    @JsonProperty("name")
    @Getter
    String name;

    @JsonProperty("creator_id")
    @Getter
    String creatorId;

    @JsonProperty("creator_name")
    @Getter
    String creatorName;

    @JsonProperty("status")
    @Getter
    String status;

    @JsonProperty("created_at")
    @Getter
    String createdAt;
}
