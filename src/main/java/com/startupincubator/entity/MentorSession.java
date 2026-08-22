package com.startupincubator.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "mentor_sessions")
@Data
public class MentorSession {

    @Id
    private String id;

    private String mentorId;

    private String startupId;

    private String sessionDate;

    private String topic;

    private String notes;

}