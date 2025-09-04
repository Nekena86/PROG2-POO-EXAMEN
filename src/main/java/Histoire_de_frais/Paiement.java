package Histoire_de_frais;

import lombok.Getter;

import java.time.Instant;

@Getter
public class Paiement {
    public enum type {ORANGE_MONEY, VIREMENT};
    private final Instant dateDePaiement;
    private final type typeDePaiement;

    public Paiement(Instant dateDePaiement, type typeDePaiement) {
        this.dateDePaiement = dateDePaiement;
        this.typeDePaiement = type.ORANGE_MONEY;
    }

}
