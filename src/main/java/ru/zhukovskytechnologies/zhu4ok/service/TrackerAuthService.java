package ru.zhukovskytechnologies.zhu4ok.service;

import org.springframework.stereotype.Service;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
public class TrackerAuthService {

  private static final String HMAC_ALGORITHM = "HmacSHA256";

  /**
   * Проверяет HMAC подпись запроса от трекера
   */
  public boolean validateSignature(String deviceId, String receivedSignature, String requestData, String secretKey) {
    try {
      String expectedSignature = calculateHMAC(requestData, secretKey);
      return expectedSignature.equals(receivedSignature);
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Вычисляет HMAC подпись для данных
   */
  public String calculateHMAC(String data, String secretKey)
          throws NoSuchAlgorithmException, InvalidKeyException {

    SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes(), HMAC_ALGORITHM);
    Mac mac = Mac.getInstance(HMAC_ALGORITHM);
    mac.init(secretKeySpec);

    byte[] hmacBytes = mac.doFinal(data.getBytes());
    return Base64.getEncoder().encodeToString(hmacBytes);
  }

  /**
   * Генерирует случайный секретный ключ для трекера
   */
  public String generateSecretKey() {
    // Генерируем случайную строку длиной 32 символа
    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    StringBuilder sb = new StringBuilder(32);

    for (int i = 0; i < 32; i++) {
      int index = (int) (Math.random() * characters.length());
      sb.append(characters.charAt(index));
    }

    return sb.toString();
  }
}