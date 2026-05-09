package com.prepc1_labs7.listener;

import com.prepc1_labs7.event.BookingCreatedEvent;
import com.prepc1_labs7.model.Booking;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

@Component
public class BookingConfirmationListener {
    @Async
    @EventListener
    public void handleBookingCreated(BookingCreatedEvent event) {
        Booking booking = event.getBooking();
        String fileName = "flight_booking_email_" + booking.getId() + ".txt";
        String content = String.format(
                """
                = CONFIRMACION DE RESERVA =
                Nombre del pasajero: %s
                Número de vuelo: %s
                Fecha de salida: %s
                Fecha de llegada: %s
                Fecha de reserva: %s
                ==
                """,
                booking.getCustomerFullName(),
                booking.getFlight().getFlightNumber(),
                booking.getFlight().getDepartureTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                booking.getFlight().getArrivalTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                booking.getBookingDate().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("Error al generar email de confirmacion: " + e.getMessage());
        }
    }
}