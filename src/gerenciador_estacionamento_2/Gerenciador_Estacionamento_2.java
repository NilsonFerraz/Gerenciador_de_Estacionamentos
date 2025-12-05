/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gerenciador_estacionamento_2;
import javax.swing.JOptionPane;
/**
 *
 * @author Nilson
 */
public class Gerenciador_Estacionamento_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String [] vaga = new String[5];
        vaga[0]= "LIVRE";
        vaga[1]= "LIVRE";
        vaga[2]= "LIVRE";
        vaga[3]= "LIVRE";
        vaga[4]= "LIVRE";
        String numero_vaga;
        int n_vaga;
        
        String [] opcao = {"Estacionar", "Desocupar", "Sair"};
        String [] tipoMenu = {"Por placa", "Por vaga"};
        String veiculo;
        String msg = "Estacionamento";
        boolean sair = false;
        boolean encontrado = false;
        boolean num_vaga = false;
        
        String opcaoMenu = (String)JOptionPane.showInputDialog(null, "Escolha o tipo de menu: ", 
               "Escolha menu",//--> Cabeçalho
               JOptionPane.QUESTION_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               tipoMenu,
              tipoMenu[0] );
        
        switch (opcaoMenu) {
            case "Por placa":
               do{
          
            String opcaoservico = (String)JOptionPane.showInputDialog(null, "O que deseja escolher?", 
               msg,//--> Cabeçalho
               JOptionPane.QUESTION_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               opcao,
              opcao[0] );
            
             switch (opcaoservico) {
                case "Estacionar":
                   veiculo = JOptionPane.showInputDialog(null,
                "Digite a placa do veiculo para estacionar: ",
                msg,
                JOptionPane.WARNING_MESSAGE);
                    
                    for(int i = 0; i< vaga.length;i++){
                        if(vaga[i].equals("LIVRE")){
                            vaga[i] = veiculo;
                            break;
                        }
                    }       
                    JOptionPane.showMessageDialog(null, "Vaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );    
                    break;
                
                case "Desocupar":
                    
                    JOptionPane.showMessageDialog(null, "Vaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );
  
                     do{
                         
                        veiculo = JOptionPane.showInputDialog(null,
                        "Digite a placa do veiculo para desocupar: ",
                                              msg,
                        JOptionPane.WARNING_MESSAGE);
                         
                        for(int i = 0; i< vaga.length;i++){
   
                        if(!vaga[i].equals("LIVRE") && vaga[i].equals(veiculo)){
                            vaga[i] = "LIVRE";
                            encontrado = true;    
                        }
                       }
                        
                        if(!encontrado){
                           JOptionPane.showMessageDialog(null, "Placa nao encontrada",
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );   
                        }
                        
                     }while(encontrado == false);
                    
                    JOptionPane.showMessageDialog(null, "A vaga foi desocupada",
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );
                    
                    JOptionPane.showMessageDialog(null, "Vaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );
                    break;
                               
                case "Sair":
                    
                    JOptionPane.showMessageDialog(null, "Programa encerrado!",
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );
                    sair = true;
                    break;
            }
        }while(sair == false);  
                
            case "Por vaga":
                
                do{
          
            String opcaoservico = (String)JOptionPane.showInputDialog(null, "O que deseja escolher?", 
               msg + "Menu por vaga",//--> Cabeçalho
               JOptionPane.QUESTION_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               opcao,
              opcao[0] );
            
             switch (opcaoservico) {
                case "Estacionar":
                
                    JOptionPane.showMessageDialog(null, "Veja quais vagas estao livres:" + 
                            "\nVaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg + " - Menu por vaga",
                            JOptionPane.INFORMATION_MESSAGE ); 
                    
                    veiculo = JOptionPane.showInputDialog(null,
                    "Digite a placa do veiculo para estacionar: ",
                     msg + " - Menu por vaga",
                     JOptionPane.WARNING_MESSAGE);
                    
                    do{
                        
                        try{

                        numero_vaga = JOptionPane.showInputDialog(null,
                        "Digite o numero da vaga : ",
                        msg + " - Menu por vaga",
                        JOptionPane.WARNING_MESSAGE);
                        n_vaga = Integer.parseInt(numero_vaga) - 1;
                        
                        if(n_vaga <=5 && vaga[n_vaga].equals("LIVRE")){
                            vaga[n_vaga] = veiculo;
                            num_vaga = true;
                        }else if(n_vaga >5 && vaga[n_vaga].equals("LIVRE")){
                            JOptionPane.showMessageDialog(null,
                            "Numero de vaga nao existe, tente novamente",
                            msg + " - Menu vaga",
                            JOptionPane.WARNING_MESSAGE);
                        } else if(n_vaga <=5 && !vaga[n_vaga].equals("LIVRE")){
                            JOptionPane.showMessageDialog(null,
                            "Esta vaga nao esta LIVRE",
                            msg + " - Menu vaga",
                            JOptionPane.WARNING_MESSAGE);
                        }
                        
                        }catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null,
                        "Digite apenas numeros",
                        msg,
                        JOptionPane.INFORMATION_MESSAGE);
                        }
                        
                    }while(num_vaga == false);
       
                    JOptionPane.showMessageDialog(null, "Vaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg + " - Menu por vaga",
                            JOptionPane.INFORMATION_MESSAGE );    
                    break;
                
                case "Desocupar":
                    
                    do{
                        JOptionPane.showMessageDialog(null, "Veja quais vagas estao livres:" + 
                            "\nVaga 1: " + vaga[0] + 
                            "\nVaga 2: " + vaga[1] + 
                            "\nVaga 3: " + vaga[2]+ 
                            "\nVaga 4: " + vaga[3]+ 
                            "\nVaga 5: " + vaga[4],
                            msg + " - Menu por vaga",
                            JOptionPane.INFORMATION_MESSAGE ); 
                    
                        veiculo = JOptionPane.showInputDialog(null,
                        "Digite a placa do veiculo para estacionar: ",
                        msg + " Menu por vaga",
                        JOptionPane.WARNING_MESSAGE);
                        
                        try{

                        numero_vaga = JOptionPane.showInputDialog(null,
                        "Digite o numero da vaga : ",
                        msg + " - Menu por vaga",
                        JOptionPane.WARNING_MESSAGE);
                        n_vaga = Integer.parseInt(numero_vaga) - 1;
                        
                        if(n_vaga <=5 && !vaga[n_vaga].equals("LIVRE")){
                            vaga[n_vaga] = "LIVRE";
                            JOptionPane.showMessageDialog(null,
                            "Vaga desocupada com sucesso!",
                            msg,
                            JOptionPane.INFORMATION_MESSAGE);
                            num_vaga = true;
                        }else if(n_vaga >5 && !vaga[n_vaga].equals("LIVRE")){
                            JOptionPane.showMessageDialog(null,
                            "Numero de vaga nao existe, tente novamente",
                            msg + " - Menu vaga",
                            JOptionPane.WARNING_MESSAGE);
                        }else if(n_vaga <=5 && vaga[n_vaga].equals("LIVRE")){
                            JOptionPane.showMessageDialog(null,
                            "Esta vaga ja esta desocupada",
                            msg + " - Menu vaga",
                            JOptionPane.WARNING_MESSAGE);
                        }
                        
                        }catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null,
                        "Digite apenas numeros",
                        msg,
                        JOptionPane.INFORMATION_MESSAGE);
                        }
                        
                    }while(num_vaga == false);
  
                    break;
                               
                case "Sair":
                    
                    JOptionPane.showMessageDialog(null, "Programa encerrado!",
                            msg,
                            JOptionPane.INFORMATION_MESSAGE );
                    sair = true;
                    break;
            }
        }while(sair == false);
      
                break;
            
        }

    }
    
}
