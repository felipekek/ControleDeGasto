/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlerdegasto;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author danie
 */
public class ControlerDeGasto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("LOCALE ATUAL: " + Locale.getDefault());
        Scanner scanner =  new Scanner(System.in);
        
        System.out.println("Digite o seu nome: ");
        String nome = scanner.nextLine();
        
        System.out.println("Quanto você gastou hoje (R$): ");
        double gasto =scanner.nextDouble();
        
        System.out.println("\n----- Resumo do Dia ----");
        System.out.println("Nome: " +nome);
        System.out.println("Gasto do dia: R$" +gasto);
        
        if(gasto >= 100){
            System.out.println("Situação: Gasto exagerado");
        } else {
            System.out.println("Situação: Gasto moderado");
        }
        
        scanner.close();
    }
    
}
