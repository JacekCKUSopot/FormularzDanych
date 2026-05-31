import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzDanych {
    public static void main(String[] args) {
        // Tworzenie głównego okna aplikacji
        JFrame frame = new JFrame("Formularz Danych");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Użycie układu siatki (3 wiersze, 2 kolumny) dla równego rozłożenia elementów
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        // Tworzenie komponentów
        JLabel labelImie = new JLabel("Imię:");
        JTextField fieldImie = new JTextField();

        JLabel labelWiek = new JLabel("Wiek:");
        JTextField fieldWiek = new JTextField();

        JButton buttonWyslij = new JButton("Wyślij");

        // Dodawanie komponentów do panelu w odpowiedniej kolejności
        panel.add(labelImie);
        panel.add(fieldImie);
        panel.add(labelWiek);
        panel.add(fieldWiek);
        panel.add(new JLabel()); // Puste miejsce w siatce obok przycisku
        panel.add(buttonWyslij);

        frame.add(panel);

        // Obsługa kliknięcia przycisku
        buttonWyslij.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Pobranie wartości z pól tekstowych
                String imie = fieldImie.getText();
                String wiek = fieldWiek.getText();

                // Wypisanie danych w konsoli
                System.out.println("Wprowadzone imię: " + imie);
                System.out.println("Wprowadzony wiek: " + wiek);
            }
        });

        // Wyświetlenie okna
        frame.setVisible(true);
    }
}
