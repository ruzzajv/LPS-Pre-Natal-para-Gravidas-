package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import javax.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Pagamento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPagamento;

    private double valor;

    @Temporal(TemporalType.DATE)
    private Date dataVencimento;

    @Temporal(TemporalType.DATE)
    private Date dataPagamento;

    private String status;

    private int totalParcelas;

    private int parcelasPagas;

    private String formaPagamento;

    private String nomePaciente;

    @OneToOne
    @JoinColumn(name = "id_consulta")
    private Consulta consulta;

    public Pagamento() {
    }

    public void processarPagamento() {
    }

    public void cancelarCobranca() {
    }

    public void gerarComprovante() {
    }

    public void verificarAtraso() {
    }

    public Long getIdPagamento() {
        return idPagamento;
    }

    public void setIdPagamento(Long idPagamento) {
        this.idPagamento = idPagamento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public int getParcelasPagas() {
        if (dataPagamento == null) {
            return 0;
        }

        if (totalParcelas <= 1 && !"CREDITO".equalsIgnoreCase(this.formaPagamento)) {
            return 1;
        }

        long mesesPassados = ChronoUnit.MONTHS.between((java.time.temporal.Temporal) this.dataPagamento, LocalDate.now());

        if (mesesPassados < 0) {
            return 0;
        }
        if (mesesPassados > totalParcelas) {
            return totalParcelas;
        }

        return (int) mesesPassados;
    }

    public String getStatusParcelas() {
        if (totalParcelas <= 1) {
            return "1 de 1 (À vista)";
        }

        int pagas = getParcelasPagas();
        if (pagas >= totalParcelas) {
            return pagas + " de " + totalParcelas + " (Quitado)";
        }
        return pagas + " de " + totalParcelas + " parcelas";
    }

}
