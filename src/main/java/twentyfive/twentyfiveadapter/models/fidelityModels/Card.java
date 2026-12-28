package twentyfive.twentyfiveadapter.models.fidelityModels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "fidelity_card")
public class Card {

    @Id
    private String id;
    private String cardGroupId;
    private String customerId;
    private String ownerId;
    private String cardCode;

    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private int scanNumberExecuted;
    private Date creationDate; //when the card is created
    private Date lastScanDate; //when the card is scanned for the last time
    private Date updateDate; //when the card is modified for the last time
    public Boolean isActive;

    private String type; //fidelity | voucher | giftcard
    private String tournamentName;
    private Double voucherAmount; //balance: points for vouchers, euros for gift cards
    private Integer tournamentPosition;
}
