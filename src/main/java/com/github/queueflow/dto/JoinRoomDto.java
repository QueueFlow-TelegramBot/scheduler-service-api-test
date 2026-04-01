package com.github.queueflow.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class JoinRoomDto {
    @JsonProperty("user_id")
    String userId;

    @JsonProperty("user_name")
    String userName;
}
