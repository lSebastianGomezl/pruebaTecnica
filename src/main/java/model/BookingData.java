package model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingData {


    private String departureDate;
    private String returnDate;

    private int adults;
    private int children;

    private String destination;
    private int    maxPrice;

    private String name;
    private String email;
    private String socialSecurityNumber;
    private String phoneNumber;

    private String uploadFilePath;
    private String promoCode;
}
