/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

import java.io.IOException;

class Main {
    public static void main(String[] args) {
        try {
            Service s = new Service();

            // Dodawanie studentów – zgodnie z Twoim oryginalnym kodem
            s.addStudent(new Student("Krzysztof", 20));
            s.addStudent(new Student("Janusz", 40));

            // Wypisywanie wszystkich studentów
            var students = s.getStudents();
            for (Student current : students) {
                System.out.println(current.ToString());
            }

        } catch (IOException e) {
            System.out.println("Błąd pliku.");
        }
    }
}














       