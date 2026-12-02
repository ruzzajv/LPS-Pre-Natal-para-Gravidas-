package entidades;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.persistence.Entity;

@Entity
public class Credito extends Pagamento {
    
    private int parcelas;
    private String bandeira; 

    public Credito() {
        super();
    }
    
    @Override
    public int getParcelasPagas() {
        if (getDataPagamento() == null || parcelas <= 0) {
            return 0;
        }

        // Converte java.util.Date (ou java.sql.Date do banco) para LocalDate com segurança
        LocalDate dataCompra = new java.sql.Date(getDataPagamento().getTime()).toLocalDate();
        long mesesPassados = ChronoUnit.MONTHS.between(dataCompra, LocalDate.now());

        if (mesesPassados < 0) return 0;
        if (mesesPassados > parcelas) return parcelas;

        return (int) mesesPassados;
    }

    @Override
    public String getStatusParcelas() {
        int pagas = getParcelasPagas();
        if (pagas >= parcelas) {
            return pagas + " de " + parcelas + " (Quitado)";
        }
        return pagas + " de " + parcelas + " parcelas";
    }


    public int getParcelas() { return parcelas; }
    public void setParcelas(int parcelas) { this.parcelas = parcelas; }

    public String getBandeira() { return bandeira; }
    public void setBandeira(String bandeira) { this.bandeira = bandeira; }
}