package com.example.sportinggo;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class SignUp extends AppCompatActivity {

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^" +
                    "(?=.*[@#$%^&+=])" +     // at least 1 special character
                    "(?=\\S+$)" +            // no white spaces
                    ".{4,}" +                // at least 4 characters
                    "$");

    Button signupButton;
    EditText mobile, email, password, username;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        username = findViewById(R.id.username);
        mobile = findViewById(R.id.mobile);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        signupButton = findViewById(R.id.SingupButton);

        db = FirebaseFirestore.getInstance();

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String usernameInput = username.getText().toString().trim();
                String passwordInput = password.getText().toString().trim();
                String emailInput = email.getText().toString().trim();
                String mobileInput = mobile.getText().toString().trim();

                if (usernameInput.isEmpty() || passwordInput.isEmpty() ||
                        emailInput.isEmpty() || mobileInput.isEmpty()) {
                    Toast.makeText(SignUp.this, "Empty fields are not allowed", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!PASSWORD_PATTERN.matcher(passwordInput).matches()) {
                    Toast.makeText(SignUp.this, "Password must contain special characters and no spaces", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
                    Toast.makeText(SignUp.this, "Invalid email address", Toast.LENGTH_LONG).show();
                    return;
                }

                if (mobileInput.length() != 10 || !mobileInput.matches("[0-9]+")) {
                    Toast.makeText(SignUp.this, "Enter a valid 10-digit mobile number", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!usernameInput.matches("[a-zA-Z]+")) {
                    Toast.makeText(SignUp.this, "Username should only contain alphabets", Toast.LENGTH_LONG).show();
                    return;
                }

                // Store to Firestore
                Map<String, Object> userMap = new HashMap<>();
                userMap.put("username", usernameInput);
                userMap.put("password", passwordInput);
                userMap.put("email", emailInput);
                userMap.put("mobile", mobileInput);

                db.collection("PlayerSignup").document(mobileInput)
                        .set(userMap)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(SignUp.this, "Signup Successful!", Toast.LENGTH_SHORT).show();
                            Intent i = new Intent(SignUp.this, HomePage.class);
                            startActivity(i);
                            finish();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(SignUp.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        });
            }
        });
    }
}
