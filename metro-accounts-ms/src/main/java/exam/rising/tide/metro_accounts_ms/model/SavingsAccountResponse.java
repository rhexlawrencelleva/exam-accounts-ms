package exam.rising.tide.metro_accounts_ms.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SavingsAccountResponse {

    private Long accountNumber;
    private String accountType;
    private Double availableBalance;
}
