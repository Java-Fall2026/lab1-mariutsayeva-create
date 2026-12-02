
package ua.hotel.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ua.hotel.model.Booking;

public class BookingDatesValidator
        implements ConstraintValidator<ValidBookingDates, Booking> {

    @Override
    public boolean isValid(
            Booking booking,
            ConstraintValidatorContext context
    ) {
        if (booking == null) {
            return true;
        }

        if (booking.checkInDate() == null
                || booking.checkOutDate() == null) {
            return true;
        }

        return booking.checkOutDate().isAfter(booking.checkInDate());
    }
}
