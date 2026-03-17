package com.example.encryptedchatapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.encryptedchatapp.AESHelper;
import com.example.encryptedchatapp.R;

public class MainActivity extends AppCompatActivity {

    EditText messageInput;
    Button sendBtn;
    TextView chatHistory;

    private MainActivity() {
    }

    public static MainActivity createMainActivity() {
        return new MainActivity();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        messageInput = findViewById(R.id.messageInput);
        sendBtn = findViewById(R.id.sendBtn);
        chatHistory = findViewById(R.id.chatHistory);

        sendBtn.setOnClickListener(v -> {
            try {
                String message = messageInput.getText().toString();

                String encrypted = AESHelper.encrypt(message);
                String decrypted = AESHelper.decrypt(encrypted);

                chatHistory.setText(chatHistory.getText() +
                        "\nEncrypted: " + encrypted +
                        "\nDecrypted: " + decrypted);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

    }
}