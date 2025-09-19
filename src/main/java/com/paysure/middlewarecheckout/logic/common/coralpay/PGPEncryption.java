package com.paysure.middlewarecheckout.logic.common.coralpay;


import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static com.paysure.middlewarecheckout.logic.common.coralpay.CoralHelper.decryptData;
import static com.paysure.middlewarecheckout.logic.common.coralpay.CoralHelper.encryptData;

public class PGPEncryption {
    public PGPEncryption() {
    }

    public static String encryptRequest(String requestJsonString, byte[] publicKey) {
        String encryptedData = null;

        try {
            encryptedData = encryptData(requestJsonString, publicKey);
        } catch (Exception var4) {
            var4.printStackTrace();
        }

        return encryptedData;
    }

    public static String encryptRequest(JSONObject requestJson, byte[] publicKey) {
        String requestString = requestJson.toString();
        return encryptRequest(requestString, publicKey);
    }

    public static String decryptResponseString(String encryptedResponseString, byte[] privateKey, String privateKeyPassword) {
        String decryptedJsonString = null;

        try {
            decryptedJsonString = decryptData(encryptedResponseString, privateKey, privateKeyPassword);
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        return decryptedJsonString;
    }

    public static JSONObject decryptResponse(String encryptedResponseString, byte[] privateKey, String privateKeyPassword) {
        JSONObject responseJson = null;

        try {
            String response = decryptResponseString(encryptedResponseString, privateKey, privateKeyPassword);
            responseJson = new JSONObject(response);
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        return responseJson;
    }

    public static String generateMD5Hash(String plainText) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = messageDigest.digest(plainText.getBytes(StandardCharsets.UTF_8));
            StringBuffer stringBuffer = new StringBuffer();

            for(int i = 0; i < bytes.length; ++i) {
                stringBuffer.append(Integer.toHexString(bytes[i] & 255 | 256).substring(1, 3));
            }

            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException var5) {
            var5.printStackTrace();
            return null;
        }
    }
}

