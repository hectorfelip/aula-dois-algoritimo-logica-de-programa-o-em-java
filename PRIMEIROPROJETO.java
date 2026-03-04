/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.primeiroprojeto;

/**
 *
 * @author Aluno
 */

import java.util.Scanner;

public class PRIMEIROPROJETO {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        String login = "amaral";
        String senha = "1423AMARAL";
      
        
        
        boolean check = false;
        
        while(!check){
        System.out.println("Insira seu login: ");
        String log = leitor.nextLine();
        
        System.out.println("Insira sua senha: ");
        String pass = leitor.nextLine();    
            
        if (login.equals(log) && senha.equals(pass)){
            System.out.println("Bem vindo "+ login);
            check = true;
        }else if (log.equals(login) && !pass.equals(senha)){
            System.out.println("Senha incorreta!");
        }else if (!log.equals(login) && pass.equals(senha)){
            System.out.println("Login incorreto!");
        }else{
            System.out.print("Login e senha incorretos!");
        }
            
        }
                
        
        
         /*
        System.out.println("Qual a sua idade? ");
        String leia = leitor.nextLine();
        */
        
        /*int numb = Integer.parseInt(log);*/
        
        /*
        System.out.println("Voce tem "+numb+" Anos de idade!");
        System.out.println();
        if (numb >= 18){
            System.out.println("voce eh maior de idade!");
        }else{
            System.out.println("Voce eh menor de idade!");
        }
        */
    }
}
