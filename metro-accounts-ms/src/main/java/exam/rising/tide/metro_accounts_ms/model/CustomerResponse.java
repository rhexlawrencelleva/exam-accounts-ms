package exam.rising.tide.metro_accounts_ms.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long customerNumber;
    private Integer transactionStatusCode;
    private String transactionStatusDescription;
}
