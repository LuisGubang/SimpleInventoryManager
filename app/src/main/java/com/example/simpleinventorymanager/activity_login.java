package com.example.simpleinventorymanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class activity_login extends AppCompatActivity {

    private EditText Email, Password;
    private Button btnLogin;
    private TextView Signup;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        auth = FirebaseAuth.getInstance();

        Email = findViewById(R.id.email);
        Password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        Signup = findViewById(R.id.signup);

        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> loginUser());
        }

        if (Signup != null) {
            Signup.setOnClickListener(v ->
                    startActivity(new Intent(activity_login.this, activity_signup.class)));
        }
    }

    private void loginUser() {
        if (Email == null || Password == null || auth == null) {
            Toast.makeText(this, "Unexpected error: missing UI/auth.", Toast.LENGTH_SHORT).show();
            return;
        }

        String email = Email.getText().toString().trim();
        String password = Password.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "All fields required!", Toast.LENGTH_SHORT).show();
            return;
        }

        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    Toast.makeText(activity_login.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(activity_login.this, activity_dashboard.class));
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(activity_login.this, e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
