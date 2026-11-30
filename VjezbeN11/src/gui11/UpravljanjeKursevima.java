package gui11;
//ovako nesto mozemo ocekivati na zavrsni

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class UpravljanjeKursevima extends JFrame {

    private JTextField poljeNaziv;
    private JTextField poljeTrajanje;
    private JTextField poljeMentor;
    private JRadioButton rbOsnovni;
    private JRadioButton rbSrednji;
    private JRadioButton rbNapredni;
    private JRadioButton rbInformatika;
    private JRadioButton rbMatematika;
    private JRadioButton rbElektrotehnika;
    private JButton dugmeDodaj;
    private JButton dugmeObrisi;
    private JButton dugmeTop3;
    private JLabel labelaLista;

    private ArrayList<Kurs> kursevi = new ArrayList<Kurs>();
    private String imeFajla = "Kursevi.txt";

    public UpravljanjeKursevima() {
        super("Upravljanje kursevima");

        setSize(850, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        JPanel lijevo = new JPanel(new GridLayout(8, 1));

        JPanel red1 = new JPanel(new FlowLayout());
        red1.add(new JLabel("Naziv:"));
        poljeNaziv = new JTextField(15);
        red1.add(poljeNaziv);

        JPanel red2 = new JPanel(new FlowLayout());
        red2.add(new JLabel("Težina:"));
        rbOsnovni = new JRadioButton("osnovni", true);
        rbSrednji = new JRadioButton("srednji");
        rbNapredni = new JRadioButton("napredni");
        ButtonGroup grupaTezina = new ButtonGroup();
        grupaTezina.add(rbOsnovni);
        grupaTezina.add(rbSrednji);
        grupaTezina.add(rbNapredni);
        red2.add(rbOsnovni);
        red2.add(rbSrednji);
        red2.add(rbNapredni);

        JPanel red3 = new JPanel(new FlowLayout());
        red3.add(new JLabel("Oblast:"));
        rbInformatika = new JRadioButton("informatika", true);
        rbMatematika = new JRadioButton("matematika");
        rbElektrotehnika = new JRadioButton("elektrotehnika");
        ButtonGroup grupaOblast = new ButtonGroup();
        grupaOblast.add(rbInformatika);
        grupaOblast.add(rbMatematika);
        grupaOblast.add(rbElektrotehnika);
        red3.add(rbInformatika);
        red3.add(rbMatematika);
        red3.add(rbElektrotehnika);

        JPanel red4 = new JPanel(new FlowLayout());
        red4.add(new JLabel("Trajanje (h):"));
        poljeTrajanje = new JTextField(10);
        red4.add(poljeTrajanje);

        JPanel red5 = new JPanel(new FlowLayout());
        red5.add(new JLabel("Mentor:"));
        poljeMentor = new JTextField(15);
        red5.add(poljeMentor);

        JPanel red6 = new JPanel(new FlowLayout());
        dugmeDodaj = new JButton("Dodaj kurs");
        red6.add(dugmeDodaj);

        JPanel red7 = new JPanel(new FlowLayout());
        dugmeObrisi = new JButton("Obriši kurs");
        red7.add(dugmeObrisi);

        JPanel red8 = new JPanel(new FlowLayout());
        dugmeTop3 = new JButton("Top 3 vodeća mentora");
        red8.add(dugmeTop3);

        lijevo.add(red1);
        lijevo.add(red2);
        lijevo.add(red3);
        lijevo.add(red4);
        lijevo.add(red5);
        lijevo.add(red6);
        lijevo.add(red7);
        lijevo.add(red8);

        JPanel desno = new JPanel(new FlowLayout());
        labelaLista = new JLabel();
        desno.add(labelaLista);

        add(lijevo);
        add(desno);

        ObradjivacDogadjaja obradjivac = new ObradjivacDogadjaja();
        dugmeDodaj.addActionListener(obradjivac);
        dugmeObrisi.addActionListener(obradjivac);
        dugmeTop3.addActionListener(obradjivac);

        ucitaj();
        osvjeziListu();
    }

    // ---------- rad sa fajlom ----------

    // Čita fajl liniju po liniju: naziv;tezina;oblast;trajanje;mentor
    private void ucitaj() {
        try {
            Scanner citac = new Scanner(new File(imeFajla));
            while (citac.hasNextLine()) {
                String[] dijelovi = citac.nextLine().split(";");
                if (dijelovi.length == 5) {
                    kursevi.add(new Kurs(dijelovi[0], dijelovi[1], dijelovi[2],
                            Integer.parseInt(dijelovi[3]), dijelovi[4]));
                }
            }
            citac.close();
        } catch (FileNotFoundException ex) {
            // fajl još ne postoji, lista ostaje prazna
        }
    }

    // Upisuje sve kurseve u fajl (prepisuje ga)
    private void sacuvaj() throws IOException {
        PrintWriter pisac = new PrintWriter(new FileWriter(imeFajla));
        for (Kurs k : kursevi) {
            pisac.println(k.uFajl());
        }
        pisac.close();
    }

    // ---------- logika ----------

    // Vraća false ako kurs sa istim nazivom već postoji
    private boolean dodaj(Kurs novi) throws IOException {
        for (Kurs k : kursevi) {
            if (k.getNaziv().equalsIgnoreCase(novi.getNaziv())) {
                return false;
            }
        }
        kursevi.add(novi);
        sacuvaj();
        return true;
    }

    private void obrisi(int indeks) throws IOException {
        kursevi.remove(indeks);
        sacuvaj();
    }

    // Tri mentora sa najviše kurseva
    private String top3() {
        ArrayList<String> mentori = new ArrayList<String>();
        ArrayList<Integer> brojevi = new ArrayList<Integer>();

        for (Kurs k : kursevi) {
            int poz = mentori.indexOf(k.getMentor());
            if (poz == -1) {
                mentori.add(k.getMentor());
                brojevi.add(1);
            } else {
                brojevi.set(poz, brojevi.get(poz) + 1);
            }
        }

        if (mentori.isEmpty()) {
            return "Nema kurseva.";
        }

        String rezultat = "Top 3 vodeća mentora:\n";
        for (int i = 1; i <= 3 && !mentori.isEmpty(); i++) {
            int najbolji = 0;
            for (int j = 1; j < brojevi.size(); j++) {
                if (brojevi.get(j) > brojevi.get(najbolji)) {
                    najbolji = j;
                }
            }
            rezultat += i + ". " + mentori.get(najbolji) + " (" + brojevi.get(najbolji) + ")\n";
            mentori.remove(najbolji);
            brojevi.remove(najbolji);
        }
        return rezultat;
    }

    // ---------- GUI ----------

    private String izabranaTezina() {
        if (rbSrednji.isSelected()) {
            return "srednji";
        } else if (rbNapredni.isSelected()) {
            return "napredni";
        } else {
            return "osnovni";
        }
    }

    private String izabranaOblast() {
        if (rbMatematika.isSelected()) {
            return "matematika";
        } else if (rbElektrotehnika.isSelected()) {
            return "elektrotehnika";
        } else {
            return "informatika";
        }
    }

    private void osvjeziListu() {
        String tekst = "<html>";
        int broj = 1;
        for (Kurs k : kursevi) {
            tekst += broj + ". " + k + "<br>";
            broj++;
        }
        if (broj == 1) {
            tekst += "Nema kurseva.";
        }
        tekst += "</html>";
        labelaLista.setText(tekst);
    }

    private void dodajKurs() {
        String naziv = poljeNaziv.getText().trim();
        String trajanjeTekst = poljeTrajanje.getText().trim();
        String mentor = poljeMentor.getText().trim();

        if (naziv.isEmpty() || trajanjeTekst.isEmpty() || mentor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Popunite sva polja.");
            return;
        }

        try {
            int trajanje = Integer.parseInt(trajanjeTekst);
            Kurs novi = new Kurs(naziv, izabranaTezina(), izabranaOblast(), trajanje, mentor);

            if (dodaj(novi)) {
                osvjeziListu();
                poljeNaziv.setText("");
                poljeTrajanje.setText("");
                poljeMentor.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Kurs sa tim nazivom već postoji.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Trajanje mora biti cijeli broj.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Greška pri upisu u fajl.");
        }
    }

    private void obrisiKurs() {
        if (kursevi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nema kurseva za brisanje.");
            return;
        }

        String unos = JOptionPane.showInputDialog(this, "Unesite redni broj kursa za brisanje:");
        if (unos == null) {
            return;
        }

        try {
            int broj = Integer.parseInt(unos.trim());

            if (broj < 1 || broj > kursevi.size()) {
                JOptionPane.showMessageDialog(this, "Ne postoji kurs sa tim brojem.");
                return;
            }

            int izbor = JOptionPane.showConfirmDialog(this,
                    "Da li ste sigurni da želite obrisati kurs " + broj + "?",
                    "Potvrda brisanja", JOptionPane.YES_NO_OPTION);

            if (izbor == JOptionPane.YES_OPTION) {
                obrisi(broj - 1);
                osvjeziListu();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Unesite ispravan broj.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Greška pri upisu u fajl.");
        }
    }

    private class ObradjivacDogadjaja implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == dugmeDodaj) {
                dodajKurs();
            }
            if (e.getSource() == dugmeObrisi) {
                obrisiKurs();
            }
            if (e.getSource() == dugmeTop3) {
                JOptionPane.showMessageDialog(UpravljanjeKursevima.this, top3());
            }
        }
    }

    public static void main(String[] args) {
        UpravljanjeKursevima forma = new UpravljanjeKursevima();
        forma.setVisible(true);
    }
}