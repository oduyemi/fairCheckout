package com.paysure.middlewarecheckout.logic.common.coralpay;

import org.apache.commons.codec.binary.Hex;
import org.bouncycastle.openpgp.PGPLiteralDataGenerator;
import org.bouncycastle.openpgp.PGPPublicKey;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Date;

public class CoralHelper {
    protected static final char[] HEXARRAY = "0123456789abcdef".toCharArray();

    public CoralHelper() {
    }

    public static void writeFileToLiteralData(OutputStream out, char fileType, InputStream inputStream, int BUFFER_SIZE) throws IOException {
        PGPLiteralDataGenerator lData = new PGPLiteralDataGenerator();
        OutputStream pOut = lData.open(out, 'b', "_CONSOLE", new Date(), new byte[BUFFER_SIZE]);
        pipeFileContents(inputStream, pOut, BUFFER_SIZE);
    }

    private static void pipeFileContents(InputStream in, OutputStream pOut, int bufSize) throws IOException {
        byte[] buf = new byte[bufSize];

        int len;
        while((len = in.read(buf)) > 0) {
            pOut.write(buf, 0, len);
        }

        pOut.close();
        in.close();
    }

    public static String encodeHexString(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];

        for(int j = 0; j < bytes.length; ++j) {
            int v = bytes[j] & 255;
            hexChars[j * 2] = HEXARRAY[v >>> 4];
            hexChars[j * 2 + 1] = HEXARRAY[v & 15];
        }

        return new String(hexChars);
    }

    public static PGPPublicKey loadPublicKey(byte[] institutionKeyBytes) {
        PGPPublicKey publicKey = null;
        if (institutionKeyBytes != null) {
            try {
                InputStream keyStream = new ByteArrayInputStream(institutionKeyBytes);
                Throwable var3 = null;

                try {
                    publicKey = Utilities.readPublicKey(keyStream);
                } catch (Throwable var13) {
                    var3 = var13;
                    throw var13;
                } finally {
                    if (keyStream != null) {
                        if (var3 != null) {
                            try {
                                keyStream.close();
                            } catch (Throwable var12) {
                                var3.addSuppressed(var12);
                            }
                        } else {
                            keyStream.close();
                        }
                    }

                }
            } catch (Exception var15) {
                publicKey = null;
                var15.printStackTrace();
            }
        }

        return publicKey;
    }

    public static PGPPublicKey loadPublicKey(String filePath) {
        PGPPublicKey publicKey = null;

        try {
            InputStream keyStream = CoralHelper.class.getResource(filePath).openStream();
            Throwable var3 = null;

            try {
                publicKey = Utilities.readPublicKey(keyStream);
            } catch (Throwable var13) {
                var3 = var13;
                throw var13;
            } finally {
                if (keyStream != null) {
                    if (var3 != null) {
                        try {
                            keyStream.close();
                        } catch (Throwable var12) {
                            var3.addSuppressed(var12);
                        }
                    } else {
                        keyStream.close();
                    }
                }

            }
        } catch (Exception var15) {
            var15.printStackTrace();
        }

        return publicKey;
    }

    public PGPPublicKey getPublicKey(byte[] publickeyArray) {
        return loadPublicKey(publickeyArray);
    }

    public static String encryptData(String data, byte[] publicKeyArray) throws Exception {
        PGPPublicKey publicKey = loadPublicKey(publicKeyArray);

        try {
            InputStream inputStream = new ByteArrayInputStream(data.getBytes());
            Throwable var4 = null;

            String var6;
            try {
                String encrpytedData = Utilities.encryptData(inputStream, publicKey, false);
                var6 = encrpytedData;
            } catch (Throwable var16) {
                var4 = var16;
                throw var16;
            } finally {
                if (inputStream != null) {
                    if (var4 != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable var15) {
                            var4.addSuppressed(var15);
                        }
                    } else {
                        inputStream.close();
                    }
                }

            }

            return var6;
        } catch (Exception var18) {
            throw var18;
        }
    }

    public static String decryptData(String encryptedData, byte[] privateKey, String privateKeyPassword) throws Exception {
        String clearData = "";
        byte[] encryptedDataArray = Hex.decodeHex(encryptedData.toCharArray());

        try {
            try {
                InputStream keyStream = new ByteArrayInputStream(privateKey);
                Throwable var6 = null;

                try {
                    try {
                        InputStream encryptedDataStream = new ByteArrayInputStream(encryptedDataArray);
                        Throwable var8 = null;

                        try {
                            clearData = Utilities.decryptData(encryptedDataStream, keyStream, privateKeyPassword.toCharArray());
                        } catch (Throwable var37) {
                            var8 = var37;
                            throw var37;
                        } finally {
                            if (encryptedDataStream != null) {
                                if (var8 != null) {
                                    try {
                                        encryptedDataStream.close();
                                    } catch (Throwable var36) {
                                        var8.addSuppressed(var36);
                                    }
                                } else {
                                    encryptedDataStream.close();
                                }
                            }

                        }
                    } catch (Exception var39) {
                        var39.printStackTrace();
                    }
                } catch (Throwable var40) {
                    var6 = var40;
                    throw var40;
                } finally {
                    if (keyStream != null) {
                        if (var6 != null) {
                            try {
                                keyStream.close();
                            } catch (Throwable var35) {
                                var6.addSuppressed(var35);
                            }
                        } else {
                            keyStream.close();
                        }
                    }

                }
            } catch (Exception var42) {
                var42.printStackTrace();
            }
        } catch (Exception var43) {
            var43.printStackTrace();
        }

        return clearData;
    }

    public static byte[] getKeyFileContentAsByteArray(String filePath) {
        try {
            File keyFile = new File(filePath);
            return Files.readAllBytes(keyFile.toPath());
        } catch (IOException var2) {
            var2.printStackTrace();
            System.out.println("Could not read public and private keys from file");
            return null;
        }
    }

    public static byte[] getStringAsByteArray(String plainText) {
        return plainText.getBytes(StandardCharsets.UTF_8);
    }
}

