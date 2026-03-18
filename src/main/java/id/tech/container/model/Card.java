package id.tech.container.model;


import jakarta.annotation.Generated;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.yaml.snakeyaml.events.Event;

import java.time.LocalDate;

@Data
@Table("cards")
public class Card {
    @Id
    private Long id;
    private String cardNumber; // Spring bunu avtomatik 'card_number' kimi oxuyacaq
    private Double balance;
    private LocalDate expiryDate; // Spring bunu avtomatik 'expiry_date' kimi oxuyacaq
    private boolean blocked;


}


