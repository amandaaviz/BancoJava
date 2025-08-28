import javax.swing.JOptionPane;

public class ContaPoupanca extends ContaCorrente3
{
    private double taxa_juros = 0.01;
    
    public ContaPoupanca(String numConta, double saldoConta){
        super(numConta,saldoConta);
    }
    
    public void renderJuros()
    {
        double total;
        total = (getSaldo()*taxa_juros) + getSaldo();
        setSaldo((getSaldo()*taxa_juros) + getSaldo());
        //JOptionPane.showMessageDialog(null, "Valor+rendimento: " + total);
    
    }
}
