package com.example.sportinggo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class Login extends AppCompatActivity {
    TextView LogText;
    EditText mobile, password;
    Button loginBtn;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        LogText = (TextView) findViewById(R.id.LogText);
        loginBtn = (Button) findViewById(R.id.loginBtn);
        mobile = (EditText) findViewById(R.id.mobile);
        password = (EditText) findViewById(R.id.password);

        db = FirebaseFirestore.getInstance(); // Use Firestore instance

        // Redirect to SignUp activity when clicked on 'LogText'
        LogText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Login.this, SignUp.class);
                startActivity(i);
            }
        });

        // Login button click handler
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mob = mobile.getText().toString().trim();
                String pass = password.getText().toString().trim();

                if (mob.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(Login.this, "Please enter valid information", Toast.LENGTH_LONG).show();
                } else {
                    // Fetch user document by mobile number (which is the document ID)
                    db.collection("PlayerSignup").document(mob).get()
                            .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                                @Override
                                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                                    if (task.isSuccessful()) {
                                        DocumentSnapshot document = task.getResult();
                                        if (document.exists()) {
                                            // Fetch the stored password and mobile
                                            String storedPassword = document.getString("password");
                                            String storedPhone = document.getString("mobile");

                                            // Log to verify what values are fetched
                                            System.out.println("Stored Phone: " + storedPhone);
                                            System.out.println("Stored Password: " + storedPassword);

                                            // Compare entered credentials with stored credentials
                                            if (mob.equals(storedPhone) && pass.equals(storedPassword)) {
                                                // Login successful, navigate to HomePage
                                                Toast.makeText(Login.this, "Login successfully", Toast.LENGTH_LONG).show();
                                                Intent i2 = new Intent(Login.this, HomePage.class);
                                                i2.putExtra("phone", storedPhone);  // Pass phone number to next activity
                                                startActivity(i2);
                                            } else {
                                                // Invalid credentials
                                                Toast.makeText(Login.this, "Invalid phone number or password", Toast.LENGTH_LONG).show();
                                            }
                                        } else {
                                            // No user found with this phone number
                                            Toast.makeText(Login.this, "User not found", Toast.LENGTH_LONG).show();
                                        }
                                    } else {
                                        // Error retrieving data
                                        Toast.makeText(Login.this, "Error retrieving data", Toast.LENGTH_LONG).show();
                                    }
                                }
                            });
                }
            }
        });
    }
}
