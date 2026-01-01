package com.example.sportinggo;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.harrywhewell.scrolldatepicker.DayScrollDatePicker;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class date extends AppCompatActivity implements PaymentResultListener {
    DayScrollDatePicker daydatepicker;
    ListView list1;
    Button pay;
    TextView t1, t2;
    DatabaseReference db2;

    String selectedSlot = "";
    String selectedDate = "";
    String phone = "";

    String myArrayList[] = {
            "6:00AM to 7:00AM", "7:00AM to 8:00AM", "8:00AM to 9:00AM", "9:00AM to 10:00AM",
            "10:00AM to 11:00AM", "11:00AM to 12:00PM", "12:00PM to 1:00PM", "1:00PM to 2:00PM",
            "2:00PM to 3:00PM", "3:00PM to 4:00PM", "4:00PM to 5:00PM", "5:00PM to 6:00PM",
            "6:00PM to 7:00PM", "7:00PM to 8:00PM", "8:00PM to 9:00PM", "9:00PM to 10:00PM",
            "10:00PM to 11:00PM", "11:00PM to 12:00AM"
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date);

        Checkout.preload(getApplicationContext());

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        db2 = database.getReference("Bookings");

        pay = findViewById(R.id.pay);
        t2 = findViewById(R.id.textretdate);
        t1 = findViewById(R.id.textret);
        list1 = findViewById(R.id.list1);

        phone = getIntent().getStringExtra("phone");

        ArrayAdapter<String> ad = new ArrayAdapter<>(date.this, android.R.layout.simple_expandable_list_item_1, myArrayList);
        list1.setAdapter(ad);

        list1.setOnItemClickListener((adapterView, view, i, l) -> {
            selectedSlot = myArrayList[i];
            t2.setText("Selected Time=" + selectedSlot);
            Toast.makeText(this, "Selected Time: " + selectedSlot, Toast.LENGTH_SHORT).show();
        });

        daydatepicker = findViewById(R.id.daydatepicker);
        daydatepicker.setStartDate(5, 3, 2024);
        daydatepicker.getSelectedDate(date -> {
            if (date != null) {
                selectedDate = date.toString();
                t1.setText("Selected Date " + selectedDate);
                Toast.makeText(this, selectedDate, Toast.LENGTH_LONG).show();
            }
        });

        pay.setOnClickListener(view -> {
            if (selectedSlot.isEmpty() || selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select date and time slot", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone == null || phone.isEmpty()) {
                Toast.makeText(this, "Phone number missing!", Toast.LENGTH_SHORT).show();
                return;
            }

            startRazorpayPayment();
            // 👈 Launch Razorpay payment
        });
    }

    private void startRazorpayPayment() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("PlayerSignup").document(phone).get().addOnSuccessListener(doc -> {
            if (doc.exists()) {
                String name = doc.getString("name");
                String mobile = doc.getString("mobile");

                Checkout checkout = new Checkout();
                checkout.setKeyID("rzp_test_RAJHs84Tye04pE"); // 🔑 Put your actual test key here

                try {
                    JSONObject options = new JSONObject();
                    options.put("name", name);
                    options.put("description", "SportingGo Booking");
                    options.put("currency", "INR");
                    options.put("amount", 10000); // ₹100

                    JSONObject prefill = new JSONObject();
                    prefill.put("email", "test@example.com");
                    prefill.put("contact", mobile);

                    options.put("prefill", prefill);
                    checkout.open(this, options);

                } catch (Exception e) {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("Razorpay", "Error in payment", e);
                }
            }
        });
    }


    @Override
    public void onPaymentSuccess(String razorpayPaymentID) {
        Toast.makeText(this, "Payment Successful: " + razorpayPaymentID, Toast.LENGTH_LONG).show();

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("PlayerSignup").document(phone).get().addOnSuccessListener(doc -> {
            if (doc.exists()) {
                String name = doc.getString("name");
                String mobile = doc.getString("mobile");

                Map<String, Object> bookingData = new HashMap<>();
                bookingData.put("name", name);
                bookingData.put("mobile", mobile);
                bookingData.put("slot", selectedSlot);
                bookingData.put("date", selectedDate);
                bookingData.put("paymentStatus", "Paid");
                bookingData.put("paymentId", razorpayPaymentID);

                db.collection("Bookings").add(bookingData)
                        .addOnSuccessListener(docRef -> Toast.makeText(this, "Booking confirmed!", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(this, "Error saving booking", Toast.LENGTH_SHORT).show());
            }
        });
    }

    @Override
    public void onPaymentError(int code, String response) {
        Toast.makeText(this, "Payment failed: " + response, Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater m = getMenuInflater();
        m.inflate(R.menu.menubar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int item_id = item.getItemId();
        if (item_id == R.id.home) {
            startActivity(new Intent(this, HomePage.class));
        } else if (item_id == R.id.contact) {
            startActivity(new Intent(this, contactus.class));
        } else if (item_id == R.id.logout) {
            startActivity(new Intent(this, Login.class));
        } else if (item_id == R.id.exit) {
            startActivity(new Intent(this, admin.class));
        } else if (item_id == R.id.mybook) {
            startActivity(new Intent(this, HomePage.class));
        } else if (item_id == R.id.whyus) {
            startActivity(new Intent(this, WhyUs.class));
        }
        return super.onOptionsItemSelected(item);
    }
}
