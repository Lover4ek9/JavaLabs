package org.example;

import org.example.model.*;
import org.example.repository.*;
import org.example.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PupsikServiceTest {
    private final PupsikRepository repository = mock(PupsikRepository.class);

    private PupsikService service() throws IOException {
        when(repository.load()).thenReturn(List.of());
        return new PupsikService(repository);
    }

    @Test
    void addsSoldier() throws IOException {
        PupsikService service = service();
        service.add("Vasyanchik", 100, 80, Rank.SERGEANT, "Soldier");
        assertInstanceOf(SoldierPupsik.class, service.getAll().getFirst());
        assertEquals("Vasyanchik", service.getAll().getFirst().getName());
        verify(repository).save(anyList());
    }

    @Test
    void addsMedic() throws IOException {
        PupsikService service = service();
        service.add("Taras", 90, 45, Rank.PRIVATE, "Medic");
        assertInstanceOf(MedicPupsik.class, service.getAll().getFirst());
    }

    @Test
    void editsPupsik() throws IOException {
        PupsikService service = service();
        service.add("Vasyanchik", 100, 80, Rank.PRIVATE, "Soldier");
        service.edit(1, "Vasyanchik", 90, 95, Rank.CAPTAIN, "Medic");
        assertEquals(95, service.getAll().getFirst().getStrength());
        assertEquals(Rank.CAPTAIN, service.getAll().getFirst().getRank());
        assertInstanceOf(MedicPupsik.class, service.getAll().getFirst());
    }

    @Test
    void deletesPupsik() throws IOException {
        PupsikService service = service();
        service.add("Vasyanchik", 100, 80, Rank.PRIVATE, "Soldier");
        service.delete(1);
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void sortsByStrength() throws IOException {
        PupsikService service = service();
        service.add("Taras", 100, 45, Rank.PRIVATE, "Medic");
        service.add("Vasyanchik", 70, 90, Rank.CAPTAIN, "Soldier");
        assertEquals("Vasyanchik", service.sort(new StrengthSort()).getFirst().getName());
        assertEquals("Taras", service.getAll().getFirst().getName());
    }

    @Test
    void sortsByHealth() throws IOException {
        PupsikService service = service();
        service.add("Vasyanchik", 50, 90, Rank.PRIVATE, "Soldier");
        service.add("Taras", 100, 45, Rank.CAPTAIN, "Medic");
        assertEquals("Taras", service.sort(new HealthSort()).getFirst().getName());
    }

    @Test
    void rejectsBlankName() throws IOException {
        PupsikService service = service();
        assertThrows(IllegalArgumentException.class,
                () -> service.add(" ", 100, 80, Rank.PRIVATE, "Soldier"));
        verify(repository, never()).save(anyList());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void rejectsInvalidCharacteristics(int value) throws IOException {
        PupsikService service = service();
        assertThrows(IllegalArgumentException.class,
                () -> service.add("Vasyanchik", value, 80, Rank.PRIVATE, "Soldier"));
        assertThrows(IllegalArgumentException.class,
                () -> service.add("Vasyanchik", 100, value, Rank.PRIVATE, "Soldier"));
    }

    @Test
    void rejectsInvalidTypeAndRank() throws IOException {
        PupsikService service = service();
        assertThrows(IllegalArgumentException.class,
                () -> service.add("Vasyanchik", 100, 80, Rank.PRIVATE, "Taras"));
        assertThrows(IllegalArgumentException.class,
                () -> service.add("Vasyanchik", 100, 80, null, "Soldier"));
    }

    @Test
    void rejectsUnknownId() throws IOException {
        PupsikService service = service();
        assertThrows(IllegalArgumentException.class, () -> service.delete(42));
        assertThrows(IllegalArgumentException.class,
                () -> service.edit(42, "Vasyanchik", 100, 80, Rank.PRIVATE, "Soldier"));
    }

    @Test
    void failedSaveKeepsArmyUnchanged() throws IOException {
        PupsikService service = service();
        doThrow(new IOException("Write error")).when(repository).save(anyList());
        assertThrows(IOException.class,
                () -> service.add("Vasyanchik", 100, 80, Rank.PRIVATE, "Soldier"));
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void loadsSavedArmyAfterRestart(@TempDir Path directory) throws IOException {
        Path path = directory.resolve("pupsiks.csv");
        PupsikService first = new PupsikService(new CsvPupsikRepository(path));
        first.add("Taras", 90, 45, Rank.PRIVATE, "Medic");
        PupsikService second = new PupsikService(new CsvPupsikRepository(path));
        assertEquals("Taras", second.getAll().getFirst().getName());
        assertInstanceOf(MedicPupsik.class, second.getAll().getFirst());
    }
}
