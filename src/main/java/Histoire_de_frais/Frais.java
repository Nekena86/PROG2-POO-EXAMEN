package Histoire_de_frais;

import lombok.Getter;

import java.time.Instant;

@Getter
public class Frais {
    public enum status {PAYEE, EN_COURS, EN_RETARD, UN_SURPLUS}

    private int id;
    private String label;
    private double montant;
    private Instant deadline;
    private status statusFrais;

    public void setStatusFrais(Instant deadline, double montant) {
        if (deadline.isBefore(Instant.now()) && montant <= 0) {
            this.statusFrais = status.EN_RETARD;
            return;
        }
        if (deadline.isAfter(Instant.now()) && montant == getMontant()) {
            this.statusFrais = status.PAYEE;
            return;
        }
        if (deadline.isAfter(Instant.now()) && montant > getMontant()) {
            this.statusFrais = status.UN_SURPLUS;
            return;
        }
        if (deadline.isAfter(Instant.now()) && montant < getMontant()) {
            this.statusFrais = status.EN_COURS;
            return;
        }
        setStatusFrais(deadline, montant);
    }
}

