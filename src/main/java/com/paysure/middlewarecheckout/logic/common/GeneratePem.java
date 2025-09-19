package com.paysure.middlewarecheckout.logic.common;

import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

import java.io.*;
import java.security.Key;

public class GeneratePem {

    private PemObject pemObject;

    public GeneratePem(Key key, String description) {
        this.pemObject = new PemObject(description, key.getEncoded());
    }

    public void print() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PemWriter pemWriter = new PemWriter(new OutputStreamWriter(outputStream));
        try {
            pemWriter.writeObject(this.pemObject);

            System.out.println(outputStream.toString());
            System.out.println(new String(outputStream.toByteArray()));
            System.out.println(String.valueOf(outputStream));
            System.out.println("--------------------");
        } finally {
            pemWriter.close();
        }
    }
    public void write(String filename) throws FileNotFoundException, IOException {
        PemWriter pemWriter = new PemWriter(new OutputStreamWriter(new FileOutputStream(filename)));
        try {
            pemWriter.writeObject(this.pemObject);
        } finally {
            pemWriter.close();
        }
    }
}
