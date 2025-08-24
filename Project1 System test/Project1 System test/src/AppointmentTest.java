import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    @Test
    public void testValidAppointment() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1); // Tomorrow
        Date futureDate = calendar.getTime();

        Appointment appointment = new Appointment("1234567890", futureDate, "Checkup");

        assertEquals("1234567890", appointment.getAppointmentId());
        assertEquals(futureDate, appointment.getAppointmentDate());
        assertEquals("Checkup", appointment.getDescription());
    }

    @Test
    public void testAppointmentIdTooLong() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345678901", calendar.getTime(), "Test");
        });
    }

    @Test
    public void testPastAppointmentDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, -1);
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", calendar.getTime(), "Test");
        });
    }

    @Test
    public void testDescriptionTooLong() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        String longDescription = "x".repeat(51);
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", calendar.getTime(), longDescription);
        });
    }

    @Test
    public void testNullFields() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        Date futureDate = calendar.getTime();

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(null, futureDate, "Test");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", null, "Test");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", futureDate, null);
        });
    }
}
