package aigis.currency_converter.model;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Conversion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fromCurrency;
    private String toCurrency;
    private Double initalMoney;
    private Double conversionMoney;
    private LocalDate time;
    @ManyToOne
    private User user;
}
