package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.*;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

/**
 * Controller handling payment-related operations.
 */
@RestController
@RequestMapping("/payment")
public class PaymentController implements BasicGetController<Payment> {

    /** The JSON table containing Payment objects. */
    @JsonAutowired(value = Payment.class, filepath = "src/main/java/com/SuryaDharmasaputraSoerosoJBusIO/json/Payment.json")
    public static JsonTable<Payment> paymentTable;

    /**
     * Retrieves the JSON table containing Payment objects.
     *
     * @return The JSON table of Payment objects
     */
    public JsonTable<Payment> getJsonTable(){
        return paymentTable;
    }

    /**
     * Returns a string indicating the payment page.
     *
     * @return A string representing the payment page
     */
    @GetMapping
    String index() { return "payment page"; }

    /**
     * Makes a booking/payment for bus seats.
     *
     * @param buyerId       The ID of the buyer
     * @param renterId      The ID of the renter
     * @param busId         The ID of the bus
     * @param busSeats      The list of bus seats to book
     * @param departureDate The departure date for the booking
     * @return BaseResponse indicating the result of the booking/payment process
     */
    @PostMapping("/makeBooking")
    BaseResponse<Payment> makeBooking(
            @RequestParam int buyerId,
            @RequestParam int renterId,
            @RequestParam int busId,
            @RequestParam List<String> busSeats,
            @RequestParam String departureDate
    ) {
        try {
            boolean isBuyerValid = Algorithm.<Account>exists(AccountController.accountTable, acc -> acc.id == buyerId);
            boolean isBusValid = Algorithm.<Bus>exists(BusController.busTable, b -> b.id == busId);
            Bus bus = Algorithm.<Bus>find(BusController.busTable, b -> b.id == busId);
            boolean isBalanceEnough = Algorithm.<Account>find(AccountController.accountTable, acc -> acc.id == buyerId).balance >= bus.price.price * busSeats.size();
            boolean isSchedule = Algorithm.<Schedule>exists(bus.schedules, s -> s.departureSchedule.equals(Timestamp.valueOf(departureDate)));

            if(!isBusValid) return new BaseResponse<>(false, "Bus tidak valid", null);
            if(!isBuyerValid) return new BaseResponse<>(false, "Pembeli tidak valid", null);
            if(!isBalanceEnough) return new BaseResponse<>(false, "Saldo tidak cukup", null);
            if(!isSchedule) return new BaseResponse<>(false, "Jadwal tidak tersedia", null);

            Payment payment = new Payment(buyerId, renterId, busId, busSeats, Timestamp.valueOf(departureDate));
            paymentTable.add(payment);
            return new BaseResponse<>(true, "Berhasil membuat booking", payment);
        } catch (Exception e) {
            return new BaseResponse<>(false, "Gagal membuat booking", null);
        }
    }

    /**
     * Accepts a payment with the specified ID.
     *
     * @param id The ID of the payment to accept
     * @return BaseResponse indicating the result of accepting the payment
     */
    @PostMapping("/{id}/accept")
    public BaseResponse<Payment> accept(@PathVariable int id){
        try{
            Payment payment = Algorithm.<Payment>find(paymentTable, p -> p.id == id);
            if(payment == null){
                return new BaseResponse<>(false, "Payment tidak ditemukan", null);
            }

            payment.status = Invoice.PaymentStatus.SUCCESS;
            return new BaseResponse<>(true, "Payment disetujui", payment);
        } catch (Exception e){
            return new BaseResponse<Payment>(false, "Gagal melakukan operasi", null);
        }
    }

    /**
     * Cancels a payment with the specified ID.
     *
     * @param id The ID of the payment to cancel
     * @return BaseResponse indicating the result of canceling the payment
     */
    @PostMapping("/{id}/cancel")
    public BaseResponse<Payment> cancel (@PathVariable int id){
        try {
            Payment payment = Algorithm.<Payment>find(paymentTable, p -> p.id == id);
            if(payment == null){
                return new BaseResponse<>(false, "Payment tidak ditemukan", null);
            }

            payment.status = Invoice.PaymentStatus.FAILED;
            return new BaseResponse<>(true, "Payment dibatalkan", payment);
        } catch (Exception e){
            return new BaseResponse<>(false, "Gagal melakukan operasi", null);
        }
    }
}