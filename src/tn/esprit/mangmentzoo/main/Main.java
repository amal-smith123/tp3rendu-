package tn.esprit.mangmentzoo.main;

import tn.esprit.zoomanagement.entities.Animal;
import tn.esprit.zoomanagement.entities.Zoo;

public class Main {
    public static void main(String[] args) {


        Zoo myZoo = new Zoo("Zoo de Tunis", "Tunis", 3);

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, false);
        Animal tigre = new Animal("Felidae", "Shere Khan", 7, true);
        Animal girafe = new Animal("Giraffidae", "Melman", 4, false);


        if (myZoo.addAnimal(lion)) {
            System.out.println(lion.getName() + " a été ajouté au zoo.");
        } else {
            System.out.println("Impossible d'ajouter " + lion.getName());
        }

        if (myZoo.addAnimal(elephant)) {
            System.out.println(elephant.getName() + " a été ajouté au zoo.");
        } else {
            System.out.println("Impossible d'ajouter " + elephant.getName());
        }

        if (myZoo.addAnimal(tigre)) {
            System.out.println(tigre.getName() + " a été ajouté au zoo.");
        } else {
            System.out.println("Impossible d'ajouter " + tigre.getName());
        }

        if (myZoo.addAnimal(girafe)) {
            System.out.println(girafe.getName() + " a été ajouté au zoo.");
        } else {
            System.out.println("Impossible d'ajouter " + girafe.getName() + " → le zoo est plein !");
        }


        System.out.println("\nListe des animaux dans le zoo :");
        myZoo.displayAnimals();

        lion.setAge(-3);
        System.out.println("\nAprès modification de l'âge de " + lion.getName() + " :");
        myZoo.displayAnimals();


        myZoo.setName("");
        System.out.println("\nNom du zoo après modification : " + myZoo.getName());
    }
}
