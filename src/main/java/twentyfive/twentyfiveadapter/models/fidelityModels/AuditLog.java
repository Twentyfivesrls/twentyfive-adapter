package twentyfive.twentyfiveadapter.models.fidelityModels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

/**
 * Registro delle operazioni effettuate (create, update, delete, punti, ...).
 * I documenti si auto-eliminano tramite indice TTL su createdAt.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "fidelity_audit_log")
public class AuditLog {

    @Id
    private String id;

    /** CARD | CARD_GROUP | CONTACT */
    private String entityType;

    /** CREATE | UPDATE | DELETE | ACTIVATE | DEACTIVATE | CHANGE_GROUP | RESET_SCANS | SCAN | ADD_POINTS | REMOVE_POINTS | CLAIM_PRIZE */
    private String operation;

    /** Id dell'entità coinvolta */
    private String entityId;

    /** Utente proprietario (per filtrare il registro) */
    private String ownerId;

    /** Descrizione leggibile dell'operazione (es. codice card, punti, categoria) */
    private String details;

    private Date createdAt;
}
