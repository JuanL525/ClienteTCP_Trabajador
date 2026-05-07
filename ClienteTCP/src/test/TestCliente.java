package test;

import clases.Cliente;

import java.util.Scanner;

public class TestCliente {

    public static void main(String[] args) throws Exception {

        String nombre = "";
        System.out.println("APP REGISTRO DE ENTRADA");
        System.out.println("Ingrese su nombre");
        Scanner scanner = new Scanner(System.in);
        nombre = scanner.nextLine();
        Cliente cli = new Cliente();
        cli.enviar(nombre);
        System.out.println("-----------------");
    }
}
