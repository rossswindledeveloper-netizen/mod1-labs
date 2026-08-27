package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class JUnitTest {

    @Test
    public void testSuccessfulAuditOutputString() {

        String eventId = "12345";
        String timestamp = "2026-08-27T13:30:00Z";

        String actual = BrokenAuditApp.formatAuditEvent(
                eventId,
                timestamp,
                "user-100",
                true,
                true
        );

        String expected =
                "12345,2026-08-27T13:30:00Z,AuthTeam,user-100,OK,true";

        assertEquals(expected, actual);
    }
    
    @Test
    public void testFailedAuditOutputString() {

        String actual = BrokenAuditApp.formatAuditEvent(
                "12345",
                "2026-08-27T13:30:00Z",
                "user-100",
                false,
                true
        );

        String expected =
                "12345,2026-08-27T13:30:00Z,AuthTeam,user-100,NOT_OK,true";

        assertEquals(expected, actual);
    }
}