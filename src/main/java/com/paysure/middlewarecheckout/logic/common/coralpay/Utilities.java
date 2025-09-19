package com.paysure.middlewarecheckout.logic.common.coralpay;


import org.apache.commons.codec.binary.Hex;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openpgp.*;
import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptor;
import org.bouncycastle.openpgp.operator.PGPContentSignerBuilder;
import org.bouncycastle.openpgp.operator.bc.*;
import org.bouncycastle.openpgp.operator.jcajce.JcaKeyFingerprintCalculator;
import org.bouncycastle.util.io.Streams;

import java.io.*;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Date;
import java.util.Iterator;

public class Utilities {
    private static final int BUFFER_SIZE = 65536;
    private static final int KEY_FLAGS = 27;
    private static final int[] MASTER_KEY_CERTIFICATION_TYPES = new int[]{19, 18, 17, 16};

    public Utilities() {
    }

    public static PGPPublicKey readPublicKey(InputStream in) throws IOException, PGPException {
        PGPPublicKeyRingCollection keyRingCollection = new PGPPublicKeyRingCollection(PGPUtil.getDecoderStream(in), new JcaKeyFingerprintCalculator());
        PGPPublicKey publicKey = null;
        Iterator<PGPPublicKeyRing> rIt = keyRingCollection.getKeyRings();

        while(publicKey == null && rIt.hasNext()) {
            PGPPublicKeyRing kRing = (PGPPublicKeyRing)rIt.next();
            Iterator<PGPPublicKey> kIt = kRing.getPublicKeys();

            while(publicKey == null && kIt.hasNext()) {
                PGPPublicKey key = (PGPPublicKey)kIt.next();
                if (key.isEncryptionKey()) {
                    publicKey = key;
                }
            }
        }

        if (publicKey == null) {
            throw new IllegalArgumentException("Can't find public key in the key ring.");
        } else if (!isForEncryption(publicKey)) {
            throw new IllegalArgumentException("KeyID " + publicKey.getKeyID() + " not flagged for encryption.");
        } else {
            return publicKey;
        }
    }

    public static PGPSecretKey readSecretKey(InputStream in) throws IOException, PGPException {
        PGPSecretKeyRingCollection keyRingCollection = new PGPSecretKeyRingCollection(PGPUtil.getDecoderStream(in), new JcaKeyFingerprintCalculator());
        PGPSecretKey secretKey = null;
        Iterator<PGPSecretKeyRing> rIt = keyRingCollection.getKeyRings();

        while(secretKey == null && rIt.hasNext()) {
            PGPSecretKeyRing keyRing = (PGPSecretKeyRing)rIt.next();
            Iterator<PGPSecretKey> kIt = keyRing.getSecretKeys();

            while(secretKey == null && kIt.hasNext()) {
                PGPSecretKey key = (PGPSecretKey)kIt.next();
                if (key.isSigningKey()) {
                    secretKey = key;
                }
            }
        }

        if (secretKey == null) {
            throw new IllegalArgumentException("Can't find private key in the key ring.");
        } else if (!secretKey.isSigningKey()) {
            throw new IllegalArgumentException("Private key does not allow signing.");
        } else if (secretKey.getPublicKey().isRevoked()) {
            throw new IllegalArgumentException("Private key has been revoked.");
        } else {
            return secretKey;
        }
    }

    public static PGPPrivateKey findPrivateKey(InputStream keyIn, long keyID, char[] pass) throws IOException, PGPException, NoSuchProviderException {
        PGPSecretKeyRingCollection pgpSec = new PGPSecretKeyRingCollection(PGPUtil.getDecoderStream(keyIn), new JcaKeyFingerprintCalculator());
        return findPrivateKey(pgpSec.getSecretKey(keyID), pass);
    }

    public static PGPPrivateKey findPrivateKey(PGPSecretKey pgpSecKey, char[] pass) throws PGPException {
        if (pgpSecKey == null) {
            return null;
        } else {
            PBESecretKeyDecryptor decryptor = (new BcPBESecretKeyDecryptorBuilder(new BcPGPDigestCalculatorProvider())).build(pass);
            return pgpSecKey.extractPrivateKey(decryptor);
        }
    }

    public static String decryptData(InputStream in, InputStream keyIn, char[] passwd) throws Exception {
        String decryptedData = "";
        Security.addProvider(new BouncyCastleProvider());
        in = PGPUtil.getDecoderStream(in);
        PGPObjectFactory pgpF = new PGPObjectFactory(in, new JcaKeyFingerprintCalculator());
        Object o = pgpF.nextObject();
        PGPEncryptedDataList enc;
        if (o instanceof PGPEncryptedDataList) {
            enc = (PGPEncryptedDataList)o;
        } else {
            enc = (PGPEncryptedDataList)pgpF.nextObject();
        }

        Iterator<PGPPublicKeyEncryptedData> it = enc.getEncryptedDataObjects();
        PGPPrivateKey sKey = null;

        PGPPublicKeyEncryptedData pbe;
        for(pbe = null; sKey == null && it.hasNext(); sKey = findPrivateKey(keyIn, pbe.getKeyID(), passwd)) {
            pbe = (PGPPublicKeyEncryptedData)it.next();
        }

        if (sKey == null) {
            throw new IllegalArgumentException("Secret key for message not found.");
        } else {
            InputStream clear = pbe.getDataStream(new BcPublicKeyDataDecryptorFactory(sKey));
            PGPObjectFactory plainFact = new PGPObjectFactory(clear, new JcaKeyFingerprintCalculator());
            Object message = plainFact.nextObject();
            if (message instanceof PGPCompressedData) {
                PGPCompressedData cData = (PGPCompressedData)message;
                PGPObjectFactory pgpFact = new PGPObjectFactory(cData.getDataStream(), new JcaKeyFingerprintCalculator());
                message = pgpFact.nextObject();
            }

            if (message instanceof PGPLiteralData) {
                PGPLiteralData ld = (PGPLiteralData)message;
                InputStream unc = ld.getInputStream();
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                Throwable var16 = null;

                try {
                    Streams.pipeAll(unc, out);
                    decryptedData = new String(out.toByteArray());
                    out.close();
                } catch (Throwable var25) {
                    var16 = var25;
                    throw var25;
                } finally {
                    if (out != null) {
                        if (var16 != null) {
                            try {
                                out.close();
                            } catch (Throwable var24) {
                                var16.addSuppressed(var24);
                            }
                        } else {
                            out.close();
                        }
                    }

                }

                return decryptedData;
            } else if (message instanceof PGPOnePassSignatureList) {
                throw new PGPException("Encrypted message contains a signed message - not literal data.");
            } else {
                throw new PGPException("Message is not a simple encrypted file - type unknown.");
            }
        }
    }

    public static void decryptData(InputStream in, OutputStream out, InputStream keyIn, char[] passwd) throws Exception {
        Security.addProvider(new BouncyCastleProvider());
        in = PGPUtil.getDecoderStream(in);
        PGPObjectFactory pgpF = new PGPObjectFactory(in, new JcaKeyFingerprintCalculator());
        Object o = pgpF.nextObject();
        PGPEncryptedDataList enc;
        if (o instanceof PGPEncryptedDataList) {
            enc = (PGPEncryptedDataList)o;
        } else {
            enc = (PGPEncryptedDataList)pgpF.nextObject();
        }

        Iterator<PGPPublicKeyEncryptedData> it = enc.getEncryptedDataObjects();
        PGPPrivateKey sKey = null;

        PGPPublicKeyEncryptedData pbe;
        for(pbe = null; sKey == null && it.hasNext(); sKey = findPrivateKey(keyIn, pbe.getKeyID(), passwd)) {
            pbe = (PGPPublicKeyEncryptedData)it.next();
        }

        if (sKey == null) {
            throw new IllegalArgumentException("Secret key for message not found.");
        } else {
            InputStream clear = pbe.getDataStream(new BcPublicKeyDataDecryptorFactory(sKey));
            PGPObjectFactory plainFact = new PGPObjectFactory(clear, new JcaKeyFingerprintCalculator());
            Object message = plainFact.nextObject();
            if (message instanceof PGPCompressedData) {
                PGPCompressedData cData = (PGPCompressedData)message;
                PGPObjectFactory pgpFact = new PGPObjectFactory(cData.getDataStream(), new JcaKeyFingerprintCalculator());
                message = pgpFact.nextObject();
            }

            if (!(message instanceof PGPLiteralData)) {
                if (message instanceof PGPOnePassSignatureList) {
                    throw new PGPException("Encrypted message contains a signed message - not literal data.");
                } else {
                    throw new PGPException("Message is not a simple encrypted file - type unknown.");
                }
            } else {
                PGPLiteralData ld = (PGPLiteralData)message;
                InputStream unc = ld.getInputStream();

                int ch;
                while((ch = unc.read()) >= 0) {
                    out.write(ch);
                }

            }
        }
    }

    public static String encryptData(InputStream input, PGPPublicKey encKey, boolean withIntegrityCheck) throws IOException, NoSuchProviderException, PGPException {
        String encryptedData = "";

        try {
            OutputStream out = new ByteArrayOutputStream();
            Throwable var5 = null;

            try {
                ByteArrayOutputStream bOut = new ByteArrayOutputStream();
                PGPCompressedDataGenerator comData = new PGPCompressedDataGenerator(1);
                CoralHelper.writeFileToLiteralData(comData.open(bOut), 'b', input, 65536);
                comData.close();
                BcPGPDataEncryptorBuilder dataEncryptor = new BcPGPDataEncryptorBuilder(2);
                dataEncryptor.setWithIntegrityPacket(withIntegrityCheck);
                dataEncryptor.setSecureRandom(new SecureRandom());
                PGPEncryptedDataGenerator encryptedDataGenerator = new PGPEncryptedDataGenerator(dataEncryptor);
                encryptedDataGenerator.addMethod(new BcPublicKeyKeyEncryptionMethodGenerator(encKey));
                byte[] bytes = bOut.toByteArray();
                OutputStream cOut = encryptedDataGenerator.open(out, (long)bytes.length);
                cOut.write(bytes);
                cOut.close();
                byte[] encrytedArray = ((ByteArrayOutputStream)out).toByteArray();
                encryptedData = Hex.encodeHexString(encrytedArray);
                out.close();
            } catch (Throwable var21) {
                var5 = var21;
                throw var21;
            } finally {
                if (out != null) {
                    if (var5 != null) {
                        try {
                            out.close();
                        } catch (Throwable var20) {
                            var5.addSuppressed(var20);
                        }
                    } else {
                        out.close();
                    }
                }

            }
        } catch (Exception var23) {
            var23.printStackTrace();
        }

        return encryptedData;
    }

    public static void encryptData(OutputStream out, String fileName, PGPPublicKey encKey, boolean armor, boolean withIntegrityCheck) throws IOException, NoSuchProviderException, PGPException {
        Security.addProvider(new BouncyCastleProvider());
        if (armor) {
            out = new ArmoredOutputStream((OutputStream)out);
        }

        ByteArrayOutputStream bOut = new ByteArrayOutputStream();
        PGPCompressedDataGenerator comData = new PGPCompressedDataGenerator(1);
        PGPUtil.writeFileToLiteralData(comData.open(bOut), 'b', new File(fileName));
        comData.close();
        BcPGPDataEncryptorBuilder dataEncryptor = new BcPGPDataEncryptorBuilder(2);
        dataEncryptor.setWithIntegrityPacket(withIntegrityCheck);
        dataEncryptor.setSecureRandom(new SecureRandom());
        PGPEncryptedDataGenerator encryptedDataGenerator = new PGPEncryptedDataGenerator(dataEncryptor);
        encryptedDataGenerator.addMethod(new BcPublicKeyKeyEncryptionMethodGenerator(encKey));
        byte[] bytes = bOut.toByteArray();
        OutputStream cOut = encryptedDataGenerator.open((OutputStream)out, (long)bytes.length);
        cOut.write(bytes);
        cOut.close();
        ((OutputStream)out).close();
    }

    public static void signEncryptFile(OutputStream out, String fileName, PGPPublicKey publicKey, PGPSecretKey secretKey, String password, boolean armor, boolean withIntegrityCheck) throws Exception {
        Provider provider = new BouncyCastleProvider();
        Security.addProvider(provider);
        if (armor) {
            out = new ArmoredOutputStream((OutputStream)out);
        }

        BcPGPDataEncryptorBuilder dataEncryptor = new BcPGPDataEncryptorBuilder(2);
        dataEncryptor.setWithIntegrityPacket(withIntegrityCheck);
        dataEncryptor.setSecureRandom(new SecureRandom());
        PGPEncryptedDataGenerator encryptedDataGenerator = new PGPEncryptedDataGenerator(dataEncryptor);
        encryptedDataGenerator.addMethod(new BcPublicKeyKeyEncryptionMethodGenerator(publicKey));
        OutputStream encryptedOut = encryptedDataGenerator.open((OutputStream)out, new byte[65536]);
        PGPCompressedDataGenerator compressedDataGenerator = new PGPCompressedDataGenerator(1);
        OutputStream compressedOut = compressedDataGenerator.open(encryptedOut, new byte[65536]);
        PGPPrivateKey privateKey = findPrivateKey(secretKey, password.toCharArray());
        PGPContentSignerBuilder signerBuilder = new BcPGPContentSignerBuilder(secretKey.getPublicKey().getAlgorithm(), 2);
        PGPSignatureGenerator signatureGenerator = new PGPSignatureGenerator(signerBuilder);
        signatureGenerator.init(0, privateKey);
        boolean firstTime = true;

        for(Iterator<String> it = secretKey.getPublicKey().getUserIDs(); it.hasNext() && firstTime; firstTime = false) {
            PGPSignatureSubpacketGenerator spGen = new PGPSignatureSubpacketGenerator();
            spGen.setSignerUserID(false, (String)it.next());
            signatureGenerator.setHashedSubpackets(spGen.generate());
        }

        signatureGenerator.generateOnePassVersion(false).encode(compressedOut);
        PGPLiteralDataGenerator literalDataGenerator = new PGPLiteralDataGenerator();
        OutputStream literalOut = literalDataGenerator.open(compressedOut, 'b', fileName, new Date(), new byte[65536]);
        FileInputStream in = new FileInputStream(fileName);
        byte[] buf = new byte[65536];

        int len;
        while((len = in.read(buf)) > 0) {
            literalOut.write(buf, 0, len);
            signatureGenerator.update(buf, 0, len);
        }

        in.close();
        literalDataGenerator.close();
        signatureGenerator.generate().encode(compressedOut);
        compressedDataGenerator.close();
        encryptedDataGenerator.close();
        if (armor) {
            ((OutputStream)out).close();
        }

    }

    public static boolean verifyFile(InputStream in, InputStream keyIn, String extractContentFile) throws Exception {
        in = PGPUtil.getDecoderStream(in);
        PGPObjectFactory pgpFact = new PGPObjectFactory(in, new JcaKeyFingerprintCalculator());
        PGPCompressedData c1 = (PGPCompressedData)pgpFact.nextObject();
        pgpFact = new PGPObjectFactory(c1.getDataStream(), new JcaKeyFingerprintCalculator());
        PGPOnePassSignatureList p1 = (PGPOnePassSignatureList)pgpFact.nextObject();
        PGPOnePassSignature ops = p1.get(0);
        PGPLiteralData p2 = (PGPLiteralData)pgpFact.nextObject();
        InputStream dIn = p2.getInputStream();
        IOUtils.copy(dIn, new FileOutputStream(extractContentFile));
        PGPPublicKeyRingCollection pgpRing = new PGPPublicKeyRingCollection(PGPUtil.getDecoderStream(keyIn), new JcaKeyFingerprintCalculator());
        PGPPublicKey key = pgpRing.getPublicKey(ops.getKeyID());
        FileOutputStream out = new FileOutputStream(p2.getFileName());
        ops.init(new BcPGPContentVerifierBuilderProvider(), key);

        int ch;
        while((ch = dIn.read()) >= 0) {
            ops.update((byte)ch);
            out.write(ch);
        }

        out.close();
        PGPSignatureList p3 = (PGPSignatureList)pgpFact.nextObject();
        return ops.verify(p3.get(0));
    }

    public static boolean isForEncryption(PGPPublicKey key) {
        return key.getAlgorithm() != 3 && key.getAlgorithm() != 17 && key.getAlgorithm() != 18 && key.getAlgorithm() != 19 ? hasKeyFlags(key, 12) : false;
    }

    private static boolean hasKeyFlags(PGPPublicKey encKey, int keyUsage) {
        if (encKey.isMasterKey()) {
            for(int i = 0; i != MASTER_KEY_CERTIFICATION_TYPES.length; ++i) {
                Iterator<PGPSignature> eIt = encKey.getSignaturesOfType(MASTER_KEY_CERTIFICATION_TYPES[i]);

                while(eIt.hasNext()) {
                    PGPSignature sig = (PGPSignature)eIt.next();
                    if (!isMatchingUsage(sig, keyUsage)) {
                        return false;
                    }
                }
            }
        } else {
            Iterator<PGPSignature> eIt = encKey.getSignaturesOfType(24);

            while(eIt.hasNext()) {
                PGPSignature sig = (PGPSignature)eIt.next();
                if (!isMatchingUsage(sig, keyUsage)) {
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean isMatchingUsage(PGPSignature sig, int keyUsage) {
        if (sig.hasSubpackets()) {
            PGPSignatureSubpacketVector sv = sig.getHashedSubPackets();
            if (sv.hasSubpacket(27) && sv.getKeyFlags() == 0 && keyUsage == 0) {
                return false;
            }
        }

        return true;
    }
}

