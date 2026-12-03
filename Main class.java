package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label judul = new Label("KALKULATOR NILAI MAHASISWA");

        TextField nama = new TextField();
        nama.setPromptText("Nama mahasiswa");

        TextField tugas = new TextField();
        tugas.setPromptText("Nilai tugas");

        TextField uts = new TextField();
        uts.setPromptText("Nilai UTS");

        TextField uas = new TextField();
        uas.setPromptText("Nilai UAS");

        Button hitung = new Button("Hitung Nilai");

        Label hasil = new Label("Hasil akan muncul di sini");

        hitung.setOnAction(event -> {

            try {
                String namaMhs = nama.getText();

                double nilaiTugas =
                        Double.parseDouble(tugas.getText());

                double nilaiUTS =
                        Double.parseDouble(uts.getText());

                double nilaiUAS =
                        Double.parseDouble(uas.getText());

                if (namaMhs.isEmpty()
                        || nilaiTugas < 0 || nilaiTugas > 100
                        || nilaiUTS < 0 || nilaiUTS > 100
                        || nilaiUAS < 0 || nilaiUAS > 100) {

                    hasil.setText("Periksa kembali data yang dimasukkan!");

                } else {

                    double akhir =
                            (nilaiTugas * 0.4) +
                            (nilaiUTS * 0.3) +
                            (nilaiUAS * 0.3);

                    String keterangan;

                    if (akhir >= 60) {
                        keterangan = "LULUS";
                    } else {
                        keterangan = "TIDAK LULUS";
                    }

                    hasil.setText(
                            "Nama: " + namaMhs +
                            "\nNilai Akhir: " + akhir +
                            "\nKeterangan: " + keterangan
                    );
                }

            } catch (NumberFormatException e) {
                hasil.setText("Masukkan nilai dalam bentuk angka!");
            }
        });

        VBox root = new VBox(
                12, judul, nama, tugas, uts, uas, hitung, hasil
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: #DDEEFF;");

        Scene scene = new Scene(root, 400, 450);

        stage.setTitle("Kalkulator Nilai Mahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



