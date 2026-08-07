package com.examly.springapp.model;

public enum Role {
    ADMIN,          // Full system access and administration
    MODERATOR,      // Moderate chat, manage sessions, user management
    ORGANIZER,      // Create events, manage sessions, create polls
    SPEAKER,        // Present/Stream, Screen Share, Join Sessions
    SPONSOR,        // View events, networking, analytics (limited)
    ATTENDEE        // Participate in events, chat, vote, networking
}