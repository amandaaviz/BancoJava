
import java.util.ArrayList;
import javax.swing.JOptionPane;
/* Declaracao da Classe Banco */
public class Banco3
{
   static ArrayList alcc = new ArrayList();
   static ArrayList alce = new ArrayList();
   static ArrayList alcp = new ArrayList();
  
   public static void main (String [] args) 
   {
    
        int opcao;
        String x;
        
    opcao=montaMenu(); 
    while (opcao!=11)
    { 
     switch(opcao)
     {
      case 1:
      //cadastrar conta
      cadastrarConta();
      break;    
      case 2:
          //excluir
      excluirConta();
      break;    
      case 3:
          //encontrarconta     
          encontrarConta();
          break; 
      case 4:
          //ordenarcontas    
        ordenarContas();
        break;
      case 5:
       /*Exibir Contas */
          ArrayList al = exibirContas();
          ArrayList al2 = exibirContasPoup();
          imprimeContas(al,al2);
          break;
      case 6:
      /*Creditar Valor */
          creditarValor();
      break;
      case 7:
      /*Debitar Valor */
      debitarValor();
      break; 
      case 8:
          transferirParaPoupanca();
          break;
    case 9: 
        rendimento();
        break;
    case 10:
        transferirOutraConta();
        break;
     }
     limpaTela();
     opcao=montaMenu();    
    }

}

   public static int montaMenu()
   {
        int opcao;
        String x= JOptionPane.showInputDialog("1 - Cadastrar Conta \n2 - Excluir Conta \n3 - Obter Conta \n4 - Ordenar Contas \n5 - Exibir Contas \n6 - Creditar Valor \n7 - Debitar Valor \n8 - Transferir para Poupança \n9 - Verificar Rendimento da Conta Poupança\n 10 - Transferir de uma conta para outra\n 11 - Sair ");
       
       opcao=Integer.parseInt(x);
       return opcao;
   }
   
   private static void cadastrarConta()
   {
           
          String conta, saldocc, saldocp;
      double saldoInicial, saldoCp;
      
      conta=JOptionPane.showInputDialog("Entre com a conta: ");
      saldocc = JOptionPane.showInputDialog("Entre com o depósito da conta corrente: ");
      saldoInicial=Double.parseDouble(saldocc);
      saldocp = JOptionPane.showInputDialog("Entre com o depósito da conta poupança: ");
      saldoCp=Double.parseDouble(saldocp);
      
        ContaEspecial ce = new ContaEspecial(conta, saldoInicial);
        alcc.add(ce);   // já que ContaEspecial herda de ContaCorrente
        alce.add(ce);
        ContaPoupanca cp = new ContaPoupanca(conta, saldoCp);
        cp.renderJuros();
        alcp.add(cp); // antes era alce
   }    
   
   private static ContaEspecial obterContaE(String numConta)
{
    ContaEspecial aux;
      for(int i=0;i<alcc.size();i++)
      {
        aux=(ContaEspecial)alcc.get(i);
    if ((aux.getNumero()).equals(numConta))
    {
      return aux;
    }
      }
      return null;
}

private static ContaPoupanca obterContaP(String numConta)
{
    ContaPoupanca aux1;
      for(int i=0;i<alcp.size();i++)
      {
        aux1=(ContaPoupanca)alcp.get(i);
    if ((aux1.getNumero()).equals(numConta))
    {
      return aux1;
    }
      }
      return null;
}
   
   private static void limpaTela()
   {
     for (int i=0; i<25; i++)
      System.out.println();
   }
   
   private static void excluirConta()
   {
       
     String conta;
     
     conta=JOptionPane.showInputDialog("Entre com a conta: ");
     ContaEspecial ce=obterContaE(conta);  
     ContaPoupanca cp=obterContaP(conta);
     removerConta(ce,cp);
     
     JOptionPane.showMessageDialog(null,"Conta excluída com sucesso!" );
      
     
   }
      
   private static void removerConta(ContaEspecial ce, ContaPoupanca cp )
   {
     alcc.remove(ce);   
     alcp.remove(cp);
   }

   
   
   


   
   private static void imprimeContas(ArrayList al, ArrayList al2)
   {
     String x;
   
     
     ContaEspecial aux;
     ContaPoupanca aux2;
     for (int i=0; i<alcc.size(); i++)
     {
      aux = ((ContaEspecial)alcc.get(i));
      aux2 = ((ContaPoupanca)alcp.get(i));
      JOptionPane.showMessageDialog(null,"Conta      SaldoCC      SaldoCP\n"+aux.getNumero()+   "        "  +aux.getSaldo()+   "        "  +aux2.getSaldo());
      
     }
     
   }
   
   private static void encontrarConta()
   {
    
    String conta, x;
    
    
    conta = JOptionPane.showInputDialog("Entre com a conta: ");
    ContaEspecial ce = obterContaE(conta);
    ContaPoupanca cp=obterContaP(conta);
    if (ce == null) {
           JOptionPane.showMessageDialog(null, "Conta não encontrada.");
           //return;
       } else{
           JOptionPane.showMessageDialog(null,"Conta      SaldoCC      SaldoCP\n"+ ce.getNumero() + "        " + ce.getSaldo() + "        "+cp.getSaldo());
    
       } 
    
   }
   
   private static void ordenarContas()
   {
    
    java.util.Collections.sort(alcc);
    JOptionPane.showMessageDialog(null,"Contas ordenadas com sucesso! ");
    
    
   }      
  
   private static ArrayList exibirContas()
   {
     return alcc;     
   }
   private static ArrayList exibirContasPoup()
   {
     return alcp;     
   }
   private static void creditarValor()
   {
       
    
    
    String conta = JOptionPane.showInputDialog("Entre com a conta: ");  
    ContaEspecial ce = obterContaE(conta);
    ContaPoupanca cp=obterContaP(conta);
    if (ce == null) {
           JOptionPane.showMessageDialog(null, "Conta não encontrada.");
           return;
       } else{
           String x = JOptionPane.showInputDialog("Entre com o valor a ser creditado: ");
           
           double valor = Double.parseDouble(x);
           ce.creditar(valor);
       }
    
    
    JOptionPane.showMessageDialog(null,"Saldo atual: \n Conta      SaldoCC      SaldoCP\n"+ ce.getNumero() + "        " + ce.getSaldo() + "        "+cp.getSaldo());
    
    
   }
   
   private static void debitarValor()
   {
     
       String conta = JOptionPane.showInputDialog("Entre com a conta: ");  
       ContaEspecial ce = obterContaE(conta);
       ContaPoupanca cp=obterContaP(conta);
       if (ce == null) {
           JOptionPane.showMessageDialog(null, "Conta não encontrada.");
           return;
       } else{
           String escolha = JOptionPane.showInputDialog("Digite 1 se você quer sacar da conta corrente ou 2 se você quer sacar da conta poupança:");
           int y = Integer.parseInt(escolha);
           String x = JOptionPane.showInputDialog("Entre com o valor a ser debitado: ");
           
           double valor = Double.parseDouble(x);
           if (y==1) {
               ce.debitar(valor);
           } else if (y==2){
               cp.debitar(valor);
               cp.renderJuros();
           }
           
           
       }
       JOptionPane.showMessageDialog(null,"          Saldo atual:          \n");
        JOptionPane.showMessageDialog(null,"Conta      SaldoCC      SaldoCP\n"+ ce.getNumero() + "        " + ce.getSaldo() + "        "+cp.getSaldo());
    
    }
    
    private static void transferirParaPoupanca()
{

    
    String contaOrigem = JOptionPane.showInputDialog("Número da conta para realizar a transferência: ");
   
    //String contaDestino = JOptionPane.showInputDialog("Conta de destino (Poupança): ");
    String x =JOptionPane.showInputDialog("Valor a transferir: "); 
    
    double valor = Double.parseDouble(x);

    ContaEspecial origem = obterContaE(contaOrigem);
    ContaPoupanca destino = obterContaP(contaOrigem);

    //for (int i = 0; i < alce.size(); i++) {
    //    ContaPoupanca cp = (ContaPoupanca) alce.get(i);
    //    if (cp.getNumero().equals(contaDestino)) {
    //        destino = cp;
    //        break;
    //    }
    //}

    if (origem != null && destino != null) {
        origem.debitar(valor);
        destino.creditar(valor);
        destino.renderJuros();// aplica juros de 1%
        JOptionPane.showMessageDialog(null, "Transferência realizada.");
    } else {
        JOptionPane.showMessageDialog(null, "Conta não encontrada.");
    }
}
private static void transferirOutraConta()
{

    
    String contaOrigem = JOptionPane.showInputDialog("Número da conta de origem: ");
   
    String contaDestino = JOptionPane.showInputDialog("Número da conta de destino: ");
    String x =JOptionPane.showInputDialog("Valor a transferir: "); 
    
    double valor = Double.parseDouble(x);

    ContaEspecial origem = obterContaE(contaOrigem);
    ContaEspecial destino = obterContaE(contaDestino);

    for (int i = 0; i < alce.size(); i++) {
        ContaEspecial ce = (ContaEspecial) alce.get(i);
        if (ce.getNumero().equals(contaDestino)) {
            destino = ce;
            break;
        }
    }

    if (origem != null && destino != null) {
        origem.debitar(valor);
        destino.creditar(valor); 
        JOptionPane.showMessageDialog(null, "Transferência realizada.");
    } else {
        JOptionPane.showMessageDialog(null, "Não foi possível realizar sua transferência, verifique se os números das contas estão corretos.");
    }
}

    private static void rendimento(){
        String conta = JOptionPane.showInputDialog("Entre com a conta: ");
           ContaPoupanca cp = obterContaP(conta);
           cp.renderJuros();
    }
}
   

