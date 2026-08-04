package atividade01;

import java.util.Scanner;

public class Atividade01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Pet pet = new Pet();


            System.out.println("Deseja inserir um pet? ");
            String resp = teclado.nextLine();

            if (resp.equalsIgnoreCase("sim")) {

                System.out.println("Insira o nome do pet: ");
                String nome = teclado.nextLine();
                pet.setNome(nome);

                System.out.println("Insira a idade do pet: ");
                int idade = teclado.nextInt();
                pet.setIdade(idade);
                teclado.nextLine();

                System.out.println("Insira a raça do pet: ");
                String raca = teclado.nextLine();
                pet.setRaca(raca);

                System.out.println("Insira o peso do pet: ");
                Double peso = teclado.nextDouble();
                pet.setPeso(peso);

                System.out.println(pet.toString());

                System.out.println("Deseja continuar inserindo?");
                String escolha = teclado.nextLine();

            } else {
                System.out.println("TCHAU :)");
            }

       
    }

}
