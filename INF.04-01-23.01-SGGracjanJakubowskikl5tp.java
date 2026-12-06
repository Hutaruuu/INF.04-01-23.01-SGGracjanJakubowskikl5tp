import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class DodajPracownika extends JFrame {

    JTextField imie = new JTextField();
    JTextField nazwisko = new JTextField();
    JTextField ileZnakow = new JTextField();
    JComboBox<String> stanowisko = new JComboBox<>(new String[]{
            "Kierownik", "Starszy programista", "Młodszy programista", "Tester"
    });

    JCheckBox litery = new JCheckBox("Małe i wielkie litery", true);
    JCheckBox cyfry = new JCheckBox("Cyfry");
    JCheckBox specjalne = new JCheckBox("Znaki specjalne");

    String haslo = "";
    String maleLitery = "abcdefghijklmnopqrstuvwxyz";
    String wielkieLitery = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    String liczby = "0123456789";
    String znakiSpecjalne = "!@#$%^&*()_+-=";

    Random los = new Random();

    public DodajPracownika() {
        setTitle("Dodaj pracownika - Gracjan Jakubowski kl5tp");
        setSize(720, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(176, 196, 222));
        setLayout(new BorderLayout(15, 15));

        JPanel dane = new JPanel(new GridLayout(3, 2, 10, 15));
        dane.setBorder(BorderFactory.createTitledBorder("Dane pracownika"));
        dane.setBackground(new Color(176, 196, 222));
        dane.add(new JLabel("Imię"));
        dane.add(imie);
        dane.add(new JLabel("Nazwisko"));
        dane.add(nazwisko);
        dane.add(new JLabel("Stanowisko"));
        dane.add(stanowisko);

        JPanel hasloPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        hasloPanel.setBorder(BorderFactory.createTitledBorder("Generowanie hasła"));
        hasloPanel.setBackground(new Color(176, 196, 222));
        hasloPanel.add(new JLabel("Ile znaków?"));
        hasloPanel.add(ileZnakow);
        hasloPanel.add(litery);
        hasloPanel.add(new JLabel(""));
        hasloPanel.add(cyfry);
        hasloPanel.add(new JLabel(""));
        hasloPanel.add(specjalne);
        hasloPanel.add(new JLabel(""));

        JButton generuj = new JButton("Generuj hasło");
        ustawPrzycisk(generuj);
        hasloPanel.add(new JLabel(""));
        hasloPanel.add(generuj);

        JPanel srodek = new JPanel(new GridLayout(1, 2, 25, 10));
        srodek.setBackground(new Color(176, 196, 222));
        srodek.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        srodek.add(dane);
        srodek.add(hasloPanel);

        JButton zatwierdz = new JButton("Zatwierdź");
        ustawPrzycisk(zatwierdz);
        zatwierdz.setPreferredSize(new Dimension(220, 35));

        JPanel dol = new JPanel();
        dol.setBackground(new Color(176, 196, 222));
        dol.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        dol.add(zatwierdz);

        add(srodek, BorderLayout.CENTER);
        add(dol, BorderLayout.SOUTH);

        generuj.addActionListener(e -> generujHaslo());
        zatwierdz.addActionListener(e -> zatwierdzDane());
    }

    void ustawPrzycisk(JButton przycisk) {
        przycisk.setBackground(new Color(70, 130, 180));
        przycisk.setForeground(Color.WHITE);
        przycisk.setFocusPainted(false);
    }

    void generujHaslo() {
        int dlugosc;
        try {
            dlugosc = Integer.parseInt(ileZnakow.getText());
            if (dlugosc < 1) {
                JOptionPane.showMessageDialog(this, "Podaj liczbę większą od 0");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Wpisz poprawną liczbę znaków");
            return;
        }

        char[] znakiHasla = new char[dlugosc];

        // Na początku hasło składa się z małych liter.
        for (int i = 0; i < dlugosc; i++) {
            znakiHasla[i] = maleLitery.charAt(los.nextInt(maleLitery.length()));
        }

        // Dodatkowe rodzaje znaków wstawiamy na kolejne pozycje.
        int pozycja = 0;
        if (litery.isSelected()) {
            znakiHasla[pozycja] = wielkieLitery.charAt(los.nextInt(wielkieLitery.length()));
            pozycja++;
            if (pozycja >= dlugosc) pozycja = 0;
        }
        if (cyfry.isSelected()) {
            znakiHasla[pozycja] = liczby.charAt(los.nextInt(liczby.length()));
            pozycja++;
            if (pozycja >= dlugosc) pozycja = 0;
        }
        if (specjalne.isSelected()) {
            znakiHasla[pozycja] = znakiSpecjalne.charAt(los.nextInt(znakiSpecjalne.length()));
        }

        haslo = new String(znakiHasla);
        JOptionPane.showMessageDialog(this, haslo);
    }

    void zatwierdzDane() {
        String tekst = "Dane pracownika: " + imie.getText() + " "
                + nazwisko.getText() + " " + stanowisko.getSelectedItem()
                + " Hasło: " + haslo;
        JOptionPane.showMessageDialog(this, tekst);
    }

    public static void main(String[] args) {
        new DodajPracownika().setVisible(true);
    }
}
