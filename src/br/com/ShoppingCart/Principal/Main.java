package br.com.ShoppingCart.Principal;

import br.com.ShoppingCart.Models.CreditCard;
import br.com.ShoppingCart.Models.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    static void main() {

        Scanner storeRegister = new Scanner(System.in);

        System.out.println("""
                ------------------------------------
                          Shopping Cart
                ------------------------------------
                
                Bem vindo ao seu carrinho de compras.
                
                """);

        System.out.println("Informe o limite do seu cartão: ");
        double balance = storeRegister.nextDouble();
        CreditCard card1 = new CreditCard(balance);

        int initiator = 1;
        while (initiator == 1) {
            System.out.println("Que item você está colocando no carrinho?");
            String itemName = storeRegister.next();

            System.out.println("Qual o preço do item? ");
            double itemPrice = storeRegister.nextDouble();
            var item = new Product(itemName, itemPrice);

            if (card1.addToCart(item)){
                System.out.println("Item adicionado ao carrinho.");
                System.out.println("Limite restante no cartão: " + card1.getBalance());
                Collections.sort(card1.getCart());
            } else {
                System.out.println("Sua compra excede o limite do seu cartão!");
                Collections.sort(card1.getCart());
                System.out.println("""
                        ------------------------------------
                        COMPRAS REALIZADAS:
                        """ + card1.getCart() + """
                        ------------------------------------
                        Saldo Restante no cartão:
                        """ + card1.getBalance());
                break;
            }

            System.out.println("""
                    Deseja continuar comprando?
                    0 -> Para fechar
                    1 -> Para adicionar mais um item no carrinho.
                    """);
            initiator = storeRegister.nextInt();

            if (initiator == 0){

                System.out.println("""
                        ------------------------------------
                        COMPRAS REALIZADAS:
                        """);
                Collections.sort(card1.getCart());
                System.out.println(card1.getCart());
                System.out.println("""
                        ------------------------------------
                        Saldo Restante no cartão:
                        """ + card1.getBalance());
            }
        }
    }
}
