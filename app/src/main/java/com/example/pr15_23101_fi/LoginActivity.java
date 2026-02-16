package com.example.pr15_23101_fi;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;
    private SharedPreferences prefs;

    private static final String PREFS_NAME = "MeditationAppPrefs";
    private static final String KEY_TOKEN = "auth_token";
    private static final String KEY_LAST_EMAIL = "last_email";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        if (prefs.getBoolean(KEY_IS_LOGGED_IN, false)) {
            navigateToMain();
            return;
        }

        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login_go);

        String lastEmail = prefs.getString(KEY_LAST_EMAIL, "");
        if (!lastEmail.isEmpty()) {
            etEmail.setText(lastEmail);
        }

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!email.contains("@")) {
                Toast.makeText(LoginActivity.this, "Некорректный email (отсутствует символ @)", Toast.LENGTH_SHORT).show();
                return;
            }

            btnLogin.setEnabled(false);
            btnLogin.setText("Вход...");

            performLoginRequest(email, password);
        });
    }

    @SuppressLint("SetTextI18n")
    private void performLoginRequest(String email, String password) {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {


            boolean isSuccess = true;
            String mockToken = "mock_jwt_token_12345";
            String mockNickName = "User";
            String mockAvatarUrl = "";

            if (isSuccess) {
                saveAuthData(mockToken, email);

                Toast.makeText(LoginActivity.this, "Вход выполнен успешно", Toast.LENGTH_SHORT).show();
                navigateToMain();
            } else {
                Toast.makeText(LoginActivity.this, "Ошибка авторизации. Проверьте данные.", Toast.LENGTH_LONG).show();
                btnLogin.setEnabled(true);
                btnLogin.setText("Sign In");
            }
        }, 1500);
    }

    private void saveAuthData(String token, String email) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_TOKEN, token);
        editor.putString(KEY_LAST_EMAIL, email);
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.apply();
    }

    private void navigateToMain() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}