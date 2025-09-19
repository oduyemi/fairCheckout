package com.paysure.middlewarecheckout.logic.common;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.paysure.middlewarecheckout.repository.main.FIRepository;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.util.io.pem.PemReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.client.RestTemplate;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.security.*;
import java.security.spec.*;
import java.util.*;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Helper {
    private static String rsaPubKey = "fairsure-pub";
    private static String rsaPrivKey = "paysure-priv";
//    private static String rsaPrivKey = "/var/checkout.service/fairsure-priv";

    private static String transformationAlgorithm = "AES/CBC/PKCS5Padding";
    private static String aesSecret = "3cLhXAYy4R3va7fp";
    private static String aesIv = "AVRxEoTWMBEqY6cQ";


    public static void SendEmail(Object userMail, String path) throws JsonProcessingException {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String reqJson = ow.writeValueAsString(userMail);

        HttpEntity<String> request =
                new HttpEntity<String>(reqJson, headers);

        System.out.println(request);
        System.out.println(reqJson);
        //Write message "reqJson" to view later------------
        try{
            ResponseEntity<String> res = restTemplate.postForEntity("http://localhost:5002/api/"+path, request, String.class);
            System.out.println(res.getStatusCode());
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            System.out.println(request);
            System.out.println(reqJson);
        }
    }

    public static Timestamp DateTime(){

        Calendar calendar = Calendar.getInstance();
        java.util.Date currentTime = calendar.getTime();
        long time = currentTime.getTime();

        return new Timestamp(time);
    }

    public static String getFinInstName(String bankCode, FIRepository fiRepository){

        var getFIName = fiRepository.findByCode(bankCode);
        System.out.println("Is bank present "+ getFIName.isPresent());
        if (getFIName.isPresent()) return getFIName.get().getName();
        return bankCode;
    }

    public static String ObjectToJson(Object data) throws JsonProcessingException {
        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        return ow.writeValueAsString(data);
    }

    public static String doTimeZoneChange(String dateStr, TimeZone sourceTimeZone, TimeZone targetTimeZone) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ");
        Date date = sdf.parse(dateStr);
        Calendar sourceCalendar = Calendar.getInstance();
        sourceCalendar.setTime(date);
        sourceCalendar.setTimeZone(sourceTimeZone);

        Calendar targetCalendar = Calendar.getInstance();
        for (int field : new int[] {Calendar.YEAR, Calendar.MONTH, Calendar.DAY_OF_MONTH, Calendar.HOUR, Calendar.MINUTE, Calendar.SECOND, Calendar.MILLISECOND}) {
            targetCalendar.set(field, sourceCalendar.get(field));
        }
        targetCalendar.setTimeZone(targetTimeZone);

        return sdf.format(targetCalendar.getTime());
    }

    public static String doTimeZoneChangeAlt(String dateStr, TimeZone sourceTimeZone, TimeZone targetTimeZone) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        Date date = sdf.parse(dateStr);
        Calendar sourceCalendar = Calendar.getInstance();
        sourceCalendar.setTime(date);
        sourceCalendar.setTimeZone(sourceTimeZone);

        Calendar targetCalendar = Calendar.getInstance();
        for (int field : new int[] {Calendar.YEAR, Calendar.MONTH, Calendar.DAY_OF_MONTH, Calendar.HOUR, Calendar.MINUTE, Calendar.SECOND, Calendar.MILLISECOND}) {
            targetCalendar.set(field, sourceCalendar.get(field));
        }
        targetCalendar.setTimeZone(targetTimeZone);

        return sdf.format(targetCalendar.getTime());
    }

    public static Date timeFormat(Date time){
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            SimpleDateFormat output = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date d = sdf.parse(String.valueOf(time));
            String formattedTime = output.format(d);
            System.out.println(formattedTime);
            return d;
        } catch (Exception e){
            System.out.println(e.getMessage());
            return time;
        }
    }



    public static String getToken() {
        String token = null;
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
//            token = ((OAuth2AuthenticationDetails) authentication.getDetails()).getTokenValue();
            System.out.println("loking for user ooo");
            System.out.println((authentication.getDetails()));
            System.out.println((authentication.getName()));
            System.out.println((authentication.getPrincipal()));
            System.out.println((authentication.getPrincipal().toString()));

            token = authentication.getName();
        }
        return token;
    }




    public static void GenerateRsaKeys() throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        Security.addProvider(new BouncyCastleProvider());
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA", "BC");
//		generator.initialize(1024);
        generator.initialize(2048);
        KeyPair pair = generator.generateKeyPair();
        PrivateKey privateKey = pair.getPrivate();
        PublicKey publicKey = pair.getPublic();

        GeneratePem generatePem = new GeneratePem(privateKey, "RSA PRIVATE KEY");
        generatePem.write(rsaPrivKey);

        GeneratePem generatePemPub = new GeneratePem(publicKey, "RSA PUBLIC KEY");
        generatePemPub.write(rsaPubKey);

        System.out.println(privateKey);
        System.out.println(publicKey);
    }

    public static BCRSAPrivateKey RetrievePrivateKey() throws IOException {
        return read(rsaPrivKey);
    }

    public static BCRSAPublicKey RetrievePublicKey() throws IOException {
        return readPub(rsaPubKey);
    }

    public static BCRSAPrivateKey read(String filename) throws FileNotFoundException, IOException {
        System.out.println(filename);
        Resource resource = new ClassPathResource(filename);
//		File file = resource.getFile();
        try (PemReader pemReader = new PemReader(new InputStreamReader(new FileInputStream(filename)))) {

            KeyFactory factory = KeyFactory.getInstance("RSA", "BC");
            var pemKey = pemReader.readPemObject();
            var keyByte = pemKey.getContent();
            PKCS8EncodedKeySpec privKeySpec = new PKCS8EncodedKeySpec(keyByte);
            return (BCRSAPrivateKey) factory.generatePrivate(privKeySpec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | NoSuchProviderException e) {
            throw new RuntimeException(e);
        }
    }

    public static BCRSAPublicKey readPub(String filename) throws FileNotFoundException, IOException {
        System.out.println(filename);
        Resource resource = new ClassPathResource(filename);
//		File file = resource.getFile();
        try (PemReader pemReader = new PemReader(new InputStreamReader(new FileInputStream(filename)))) {

            KeyFactory factory = KeyFactory.getInstance("RSA", "BC");
            var pemKey = pemReader.readPemObject();
            var keyByte = pemKey.getContent();
            X509EncodedKeySpec pubKeySpec = new X509EncodedKeySpec(keyByte);
            return (BCRSAPublicKey) factory.generatePublic(pubKeySpec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | NoSuchProviderException e) {
            throw new RuntimeException(e);
        }
    }


    public static String RsaEncrypt(String data) throws NoSuchPaddingException, NoSuchAlgorithmException,
            NoSuchProviderException, IOException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Security.addProvider(new BouncyCastleProvider());

//		byte[] encryptedBytes = data.getBytes("UTF8");
        byte[] encryptedBytes = data.getBytes();
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
        cipher.init(Cipher.ENCRYPT_MODE, (Key) RetrievePublicKey());
        byte[] enccryptedMessage = cipher.doFinal(encryptedBytes);
        return Base64.getEncoder().encodeToString(enccryptedMessage);
    }

    public static String RsaDecrypt(String encryptedMessage) throws NoSuchPaddingException, NoSuchAlgorithmException,
            NoSuchProviderException, IOException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException {
//		try {
        Security.addProvider(new BouncyCastleProvider());
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedMessage);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
        cipher.init(Cipher.DECRYPT_MODE, (Key) RetrievePrivateKey());
        byte[] decryptedMessage = cipher.doFinal(encryptedBytes);
        return new String(decryptedMessage,"UTF8");
//		} catch (NoSuchPaddingException | NoSuchAlgorithmException | NoSuchProviderException | IOException |
//				IllegalBlockSizeException | BadPaddingException |  InvalidKeyException e) {
//			e.printStackTrace();
//			System.out.println(e.getMessage());
//			throw new Exception("Error decrypting data");
//		}
    }



    public static String encryptAES(String input) throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidAlgorithmParameterException, InvalidKeyException,
            BadPaddingException, IllegalBlockSizeException, UnsupportedEncodingException {

        IvParameterSpec initVector = new IvParameterSpec(aesIv.getBytes("UTF-8"));
        SecretKeySpec skeySpec = new SecretKeySpec(aesSecret.getBytes("UTF-8"), "AES");

        System.out.println(input);
        System.out.println("doing enc");

//        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Cipher cipher = Cipher.getInstance(transformationAlgorithm);

        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, initVector);
        byte[] cipherText = cipher.doFinal(input.getBytes());
//        StringBuilder stringBuffer = new StringBuilder();
//        for (byte bytes : cipherText) {
//            stringBuffer.append(String.format("%02x", bytes & 0xff));
//        }
//        System.out.println("enc done");
//        System.out.println(stringBuffer.toString());
//        return stringBuffer.toString();
        return Hex.toHexString(cipherText);
    }


    public static String decryptAES(String cipherText) throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidAlgorithmParameterException, InvalidKeyException,
            BadPaddingException, IllegalBlockSizeException, UnsupportedEncodingException {

        IvParameterSpec initVector = new IvParameterSpec(aesIv.getBytes("UTF-8"));
        SecretKeySpec skeySpec = new SecretKeySpec(aesSecret.getBytes("UTF-8"), "AES");

        Cipher cipher = Cipher.getInstance(transformationAlgorithm);
        cipher.init(Cipher.DECRYPT_MODE, skeySpec, initVector);
        System.out.println("doing dec");
        byte[] plainText = cipher.doFinal(Hex.decode(cipherText));

        System.out.println("dec done");
        System.out.println(new String(plainText));
        return new String(plainText);
    }



    public static String DoIswHtmlAuth(String ACSUrl, String JWT, String MD) {
        return
                "<body onload ='iswAuthForm.submit()'>\n" +
                        "  <form id=\"iswAuthForm\" action="+ACSUrl+" method=\"post\">\n" +
                        "    <input name=\"JWT\" value="+JWT+">\n" +
                        "    <input name=\"CardinalJWT\" value="+JWT+">\n" +
                        "    <input name=\"MD\" value="+MD+">\n" +
                        "  </form>\n" +
                        "</body>";
    }


}
