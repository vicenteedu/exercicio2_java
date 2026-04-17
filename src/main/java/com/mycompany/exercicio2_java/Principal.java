package com.mycompany.exercicio2_java;
import java.util.Scanner;
public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int idade;
        
        System.out.println("Digite sua idade: ");
        idade = sc.nextInt();
        
        if (idade>=18){
            System.out.println("A pessoa tem 18 anos ou mais. Ela PODE votar");
        }
        else{
            System.out.println("A pessoa tem menos de 18 anos. Ela NAO PODE votar.");
        }
        
        sc.close();
        }
        
        
        
    }

