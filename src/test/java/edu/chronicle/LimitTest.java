package edu.chronicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LimitTest {
    @TempDir Path directory;
    private final Clock clock = Clock.systemUTC();

    @Test void returnsLastEntriesInOrder() throws Exception {
        Path file = directory.resolve("journal.txt");

        Files.write(file, List.of("First", "Second", "Third"));

        Journal journal = new Journal(file, clock);

        assertEquals(List.of("Second", "Third"), journal.list(2));
    }

    @Test void returnsAllEntriesWhenLimitIsGreater() throws Exception {
        Path file = directory.resolve("journal.txt");

        Files.write(file, List.of("First", "Second"));

        Journal journal = new Journal(file, clock);

        assertEquals(List.of("First", "Second"), journal.list(5));
    }

    @Test void emptyJournalReturnsEmptyList() throws Exception {
        Path file = directory.resolve("journal.txt");
        Files.createFile(file);
        assertTrue(new Journal(file, clock).list(5).isEmpty());
    }
}
