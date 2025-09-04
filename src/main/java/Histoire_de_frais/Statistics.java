package Histoire_de_frais;


import lombok.Getter;

import java.time.Instant;
import java.util.List;
import java.util.stream.Stream;

@Getter
public class Statistics extends Etudiant{

    public List<Frais> getLateFee(List<Frais> frais, Instant t){
        return frais.stream()
                .filter(fee -> (fee.getStatusFrais() == Frais.status.EN_RETARD && fee.getDeadline().isBefore(t))

    }

    public double getTotalMissingFees(List<Frais> frais, Instant t){
        return getLateFee(frais, t).stream()
                .mapToDouble(fee -> fee.getMontant()).sum();
    }

    public double getTotalPaidByStudent(Etudiant etudiant,List<Frais> frais, Instant t){

    }
}
