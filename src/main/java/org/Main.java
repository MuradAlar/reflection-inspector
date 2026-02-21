package org;

public class Main {
        public static void main(String[] args) {
            SecretUser user = new SecretUser();
            System.out.println("BEFORE INSPECTION");
            user.login();

            System.out.println("\nRUNNING INSPECTOR");
            Inspector.inspect(user);

            System.out.println("\nAFTER INSPECTION");
            user.login();
            user.printStatus();
        }
    }
