package com.example.demo.utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ResumeParser {


    public static String extractText(MultipartFile file) throws Exception {
        String fileName = file.getOriginalFilename();
        InputStream inputStream = file.getInputStream();

        if (fileName != null && fileName.endsWith(".pdf")) {
            PDDocument document = PDDocument.load(inputStream);
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            document.close();
            return text;
        } else if (fileName != null && fileName.endsWith(".docx")) {
            XWPFDocument doc = new XWPFDocument(inputStream);
            StringBuilder sb = new StringBuilder();
            for (XWPFParagraph para : doc.getParagraphs()) {
                sb.append(para.getText()).append(" ");
            }
            doc.close();
            return sb.toString();
        } else {
            throw new IllegalArgumentException("Unsupported file format");
        }
    }

    // Utility method to extract words from text
    public static List<String> extractWords(String text) {
        return new ArrayList<>(Arrays.asList(text.toLowerCase().split("\\W+")));
    }

    // Wrapper method for parsing a resume (can be called externally)
    public static String parseResume(MultipartFile file) throws Exception {
        return extractText(file);
    }
}
