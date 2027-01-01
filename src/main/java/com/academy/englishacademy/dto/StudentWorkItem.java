package com.academy.englishacademy.dto;

import com.academy.englishacademy.entity.LearningResource;
import com.academy.englishacademy.entity.StudentSubmission;

/** A student-facing view of one published assignment and its submission state. */
public class StudentWorkItem {
    private final LearningResource assignment;
    private final StudentSubmission submission;
    private final String status;

    public StudentWorkItem(LearningResource assignment,
                           StudentSubmission submission,
                           String status) {
        this.assignment = assignment;
        this.submission = submission;
        this.status = status;
    }

    public LearningResource getAssignment() { return assignment; }
    public StudentSubmission getSubmission() { return submission; }
    public String getStatus() { return status; }
}
