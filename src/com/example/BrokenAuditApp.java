package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public class BrokenAuditApp {

	private static final String OUTPUT_FILE = "c:\\temp\\stage0_output.txt";
	private static final String TEAM_NAME = "AuthTeam";

	private static final Set<String> KNOWN_USERS = Set.of("user-100", "user-200", "user-300");

	private static final String HEADER = "event_id,timestamp,team,user,result,known";

	/**
	 * Runs the audit process using the supplied test events.
	 */
	private static void runAudit() throws IOException {

		Object[][] attempts = { { "user-100", true }, { "user-200", false }, { "user-100", false },
				{ "user-999", true } };

		writeAuditEvents(attempts);
	}

	/**
	 * Writes each audit attempt to the log file. Existing audit records are
	 * preserved.
	 */
	private static void writeAuditEvents(Object[][] attempts) throws IOException {

		Path outputPath = Path.of(OUTPUT_FILE);

		// Make sure C:\temp exists before attempting to create the file.
		Path parent = outputPath.getParent();

		if (parent != null) {
			Files.createDirectories(parent);
		}

		boolean needsHeader = Files.notExists(outputPath) || Files.size(outputPath) == 0;

		try (FileWriter writer = new FileWriter(OUTPUT_FILE, true)) {

			if (needsHeader) {
				writer.write(HEADER + System.lineSeparator());
			}

			for (Object[] attempt : attempts) {

				String userId = (String) attempt[0];
				boolean successful = (boolean) attempt[1];

				String line = createAuditEvent(userId, successful);

				writer.write(line + System.lineSeparator());
			}
		}
	}

	/**
	 * Creates one formatted audit event.
	 */
	private static String createAuditEvent(String userId, boolean successful) {

	    String eventId = UUID.randomUUID().toString();
	    String timestamp = Instant.now().toString();
	    boolean knownUser = KNOWN_USERS.contains(userId);

	    return formatAuditEvent(
	            eventId,
	            timestamp,
	            userId,
	            successful,
	            knownUser
	    );
	}
	
	static String formatAuditEvent(
	        String eventId,
	        String timestamp,
	        String userId,
	        boolean successful,
	        boolean knownUser) {

	    String result = successful ? "OK" : "NOT_OK";

	    return eventId
	            + "," + timestamp
	            + "," + TEAM_NAME
	            + "," + userId
	            + "," + result
	            + "," + knownUser;
	}

	public static void main(String[] args) {

		try {

			runAudit();

			System.out.println("Audit events written to: " + Path.of(OUTPUT_FILE).toAbsolutePath());

		} catch (IOException e) {

			System.err.println("Unable to write the audit log: " + e.getMessage());

			System.exit(1);
		}
	}
}