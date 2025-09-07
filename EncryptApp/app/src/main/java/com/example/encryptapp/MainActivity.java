package com.example.encryptapp;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private TextView encryptedText;
    private Button encryptButton;

    private static final String MODULUS = "qH2KwwF8sG91CCyu-FvWYPpNgFzmQlOt6NgIDkxLZ0RlGxWnVi0TPd3C1wmua1nYqm54sDrlBmZjMn3VIvboJFo4m2qqKXaLv-AwMy0_QxUuMTCvyExd_632W-uPGq2KgFM1a0-L-akCNNUJGlulOHUxeORg_G34kZSXPfxBa_M4YcPxiJSuI35FLSIfCplDi2qPN0cqHNvLcmdEKgb9DbXqwNhHhhSK5yWLBZlTKyLhIU0HewUJWG-J5GdUZv7dnUzE5Cl2SF4u91LKCLw3nSWoHrHwE-CGoNFNLC3ScBJbkWbLeVeFXNx5YTf2pUR4bVHTrglBwHtMuGq0NDnDiQ"; // Base64 string for modulus
    private static final String EXPONENT = "AQAB"; 

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputText = findViewById(R.id.inputText);
        encryptedText = findViewById(R.id.encryptedText);
        encryptButton = findViewById(R.id.encryptButton);

        encryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = inputText.getText().toString();
                if (!input.isEmpty()) {
                    String encryptedString = encryptWithPublicKey(input);
                    encryptedText.setText("Encrypted Text: " + encryptedString);
                } else {
                    encryptedText.setText("Please enter some text.");
                }
            }
        });
    }

    private String encryptWithPublicKey(String input) {
        try {
            BigInteger modulus = new BigInteger(1, Base64.decode(MODULUS, Base64.URL_SAFE));
            BigInteger exponent = new BigInteger(1, Base64.decode(EXPONENT, Base64.URL_SAFE));

            RSAPublicKey rsaPublicKey = generateRSAPublicKey(modulus, exponent);

            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher.init(Cipher.ENCRYPT_MODE, rsaPublicKey);

            byte[] encryptedBytes = cipher.doFinal(input.getBytes("UTF-8"));

            return Base64.encodeToString(encryptedBytes, Base64.DEFAULT);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error during encryption";
        }
    }

    private RSAPublicKey generateRSAPublicKey(BigInteger modulus, BigInteger exponent) throws Exception {
        RSAPublicKeySpec keySpec = new RSAPublicKeySpec(modulus, exponent);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return (RSAPublicKey) keyFactory.generatePublic(keySpec);
    }
}
