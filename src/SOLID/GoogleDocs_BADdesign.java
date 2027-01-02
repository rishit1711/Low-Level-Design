package SOLID;

import java.util.*;

public class GoogleDocs_BADdesign {

    // BAD DESIGN
    List<String> documentElements = new ArrayList<>();
    String renderDocument;

    // Adding text
    void addText(String text) {
        documentElements.add(text);
    }

    // Adding image
    void addImage(String path) {
        documentElements.add(path);
    }

    // Rendering document
    String getRenderDocument() {
        renderDocument = "";

        for (String element : documentElements) {
            renderDocument += element + "\n";
        }

        return renderDocument;
    }

    public static void main(String[] args) {
        GoogleDocs_BADdesign doc = new GoogleDocs_BADdesign();

        doc.addText("Hello World");
        doc.addText("Welcome to Google Docs");
        doc.addImage("image.png");

        System.out.println(doc.getRenderDocument());
    }
}