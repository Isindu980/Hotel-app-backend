package com.example.HotelM.service;

import com.example.HotelM.dto.PaymentResponseDTO;
import com.example.HotelM.entity.Booking;
import com.example.HotelM.entity.Payment;
import com.example.HotelM.entity.Room;
import com.example.HotelM.repository.BookingRepository;
import com.example.HotelM.repository.PaymentRepository;
import com.example.HotelM.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final MailService mailService;

    public PaymentService(PaymentRepository paymentRepository, BookingRepository bookingRepository, RoomRepository roomRepository, MailService mailService) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.mailService = mailService;
    }

    public PaymentResponseDTO makePayment(int bookingId, double amount) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        double totalPaid = paymentRepository.findByBookingId(bookingId).stream()
                .mapToDouble(Payment::getAmount).sum();

        if (totalPaid >= booking.getTotalAmount()) {
            booking.setStatus("COMPLETED");

            Room room = booking.getRoom();
            room.setAvailable(true);
            roomRepository.save(room);

            bookingRepository.save(booking);

            String email = booking.getCustomer().getEmail();
            String subject = "Booking Invoice - #" + booking.getId();
            String body = "Dear " + booking.getCustomer().getFname() + ",\n\n"
                    + "Thank you for your payment.\n\n"
                    + "Booking ID: " + booking.getId() + "\n"
                    + "Room Number: " + room.getRoomNumber() + "\n"
                    + "Total Amount Paid: " + booking.getTotalAmount() + "\n"
                    + "Status: " + booking.getStatus() + "\n\n"
                    + "We look forward to your stay.\n\n"
                    + "Best Regards,\nHotel Management";

            mailService.sendInvoice(email, subject, body);
        }

        return mapToResponseDTO(savedPayment);
    }

    public List<PaymentResponseDTO> getPaymentsForBooking(int bookingId) {
        return paymentRepository.findByBookingId(bookingId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private PaymentResponseDTO mapToResponseDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setBookingId(payment.getBooking().getId());
        dto.setCustomerId(payment.getBooking().getCustomer().getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentDate(payment.getPaymentDate());
        return dto;
    }

    public void deletePayment(int paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        paymentRepository.delete(payment);
    }

}
