import Histoire_de_frais.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StatisticsTest {
    private Statistics statistics;

    @BeforeEach
    void setUP(){
        statistics = new Statistics();
        statistics.setId(1);
    }

    @Test
    void testTotalMissingFees(){
       assert (statistics.getTotalMissingFees(null, null) == 0);

    }
}
