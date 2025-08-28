

public class ContaCorrente3 
{
  private String numero;
  protected double saldo;
  
  public ContaCorrente3(String numConta,double saldoConta)
  {
    numero = numConta;
    saldo = saldoConta;
  }     
  
  public void creditar(double valor)
  {
    saldo=saldo+valor;
  }
  
  public void debitar(double valor)
  {
    if (saldo >= valor)
    {
      saldo = saldo - valor;
    }
  }

  public double getSaldo()
  {
   return saldo;
  }
  
  /* Método para retornar o Número da Conta */
  public String getNumero()
  {
     return numero;
  }

  /*Método para atribuir o Número da Conta*/
  
  public void setNumero(String n)
  {
    numero = n;
  }
   /* Método para atribuir o Saldo da Conta */
  public void setSaldo(double s)
  {
    saldo = s;
  }
}

