package com.github.queueflow.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Room {
    @JsonProperty("room_id")
    String roomId;

    @JsonProperty("name")
    String name;

    @JsonProperty("creator_id")
    String creatorId;

    @JsonProperty("creator_name")
    String creatorName;

    @JsonProperty("status")
    String status;

    @JsonProperty("created_at")
    String createdAt;
}
