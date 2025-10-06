package com.pdf;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class Ozgecmisodev {

    public static void main(String[] args) {
        try (PDDocument document = new PDDocument()) {

        	System.out.println("Working dir: " + System.getProperty("user.dir"));

        	
        	PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);

            // ✅ Arial fontunu yükle
            File fontFile = new File("C:/Windows/Fonts/arial.ttf"); // Windows sistem yolu (Linux/Mac'te farklı olabilir)
            PDType0Font font = PDType0Font.load(document, fontFile);

            // 📷 FOTOĞRAF
            PDImageXObject photo = PDImageXObject.createFromFile("foto.jpg", document);
            content.drawImage(photo, 50, 650, 100, 100); // konum ve boyut

            // 👤 KİŞİSEL BİLGİLER
            content.beginText();
            content.setFont(font, 14);
            content.newLineAtOffset(200, 720);
            content.showText("Ad: Ali Kaya");
            content.newLineAtOffset(0, -20);
            content.showText("E-posta: ali.kaya@example.com");
            content.newLineAtOffset(0, -20);
            content.showText("Telefon: 0555 123 45 67");
            content.endText();

            // 💼 İŞ DENEYİMLERİ
            content.beginText();
            content.setFont(font, 12); // Arial olarak ayarlandı
            content.newLineAtOffset(50, 580);
            content.showText("İş Deneyimleri:");
            content.newLineAtOffset(0, -20);
            content.showText("- ABC Şirketi (2020 - 2022): Yazilim Geliştirici");
            content.newLineAtOffset(0, -20);
            content.showText("- XYZ Teknoloji (2018 - 2020): Stajyer");
            content.newLineAtOffset(0, -20);
            content.showText("- QWE Ltd. (2017 - 2018): Teknik Asistan");
            content.endText();

            content.close();

            document.save("ozgecmis.pdf");
            System.out.println("PDF başarıyla oluşturuldu!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
