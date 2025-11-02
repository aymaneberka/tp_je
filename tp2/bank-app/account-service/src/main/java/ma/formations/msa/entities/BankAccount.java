package ma.formations.msa.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
@Entity
public class BankAccount {
    @Id
    private String id;

    private Double balance;
    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private String currency;

    // Clé étrangère logique vers le customer
    private Long customerId;

    // pas stocké en DB: info enrichie à l'appel (join via Feign)
    @Transient
    private Customer customer;
}
