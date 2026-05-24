package ra.edu.ptit_cntt2_it211_session8_ex2.model.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookTicketRequest {

    @NotBlank(message = "Mã chuyến bay không được để trống")
    private String flightNumber;

    @NotBlank(message = "Tên hành khách không được để trống")
    private String passengerName;
}
