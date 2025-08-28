import javax.swing.JOptionPane;

public class ContaEspecial extends ContaCorrente3
{
    private double limite_credito = 1000;

    public ContaEspecial(String numConta, double saldoConta){
        super(numConta, saldoConta);
    }

    public void debitar(double valor) {
        if (getSaldo() - valor >= -limite_credito) {
            setSaldo(getSaldo() - valor);
        } else {
            JOptionPane.showMessageDialog(null, "Você ultrapassou de limite de crédito");
        }
    }
}

                