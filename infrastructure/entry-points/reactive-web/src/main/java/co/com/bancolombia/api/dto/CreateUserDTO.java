package co.com.bancolombia.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateUserDTO (String firstName, String lastName, LocalDate birthDate, String address, String phoneNumber,
        String email, BigDecimal baseSalary) {

    
}
