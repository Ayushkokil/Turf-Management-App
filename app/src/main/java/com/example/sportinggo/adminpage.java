package com.example.sportinggo;

import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.view.Gravity;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.CollectionReference;

public class adminpage extends AppCompatActivity {

    TableLayout tableLayout;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adminpage);

        tableLayout = findViewById(R.id.tableLayout);
        db = FirebaseFirestore.getInstance();

        loadBookings();
    }

    private void loadBookings() {
        CollectionReference bookingsRef = db.collection("Bookings");

        bookingsRef.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                int srNo = 1;
                for (QueryDocumentSnapshot document : task.getResult()) {
                    String mobile = document.getString("mobile");
                    String slot = document.getString("slot");
                    String date = document.getString("date"); // Fetch date

                    TableRow row = new TableRow(adminpage.this);
                    row.setLayoutParams(new TableRow.LayoutParams(
                            TableRow.LayoutParams.MATCH_PARENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    row.setWeightSum(4); // Updated weightSum to 4

                    TextView srView = createTextView(String.valueOf(srNo++));
                    TextView mobView = createTextView(mobile);
                    TextView slotView = createTextView(slot);
                    TextView dateView = createTextView(date); // Add date view

                    row.addView(srView);
                    row.addView(mobView);
                    row.addView(slotView);
                    row.addView(dateView); // Add to row

                    tableLayout.addView(row);
                }
            } else {
                // Handle error if needed
            }
        });
    }

    private TextView createTextView(String text) {
        TextView tv = new TextView(this);
        tv.setLayoutParams(new TableRow.LayoutParams(0,
                TableRow.LayoutParams.WRAP_CONTENT, 1));
        tv.setText(text);
        tv.setPadding(10, 20, 10, 20);
        tv.setTextColor(getResources().getColor(android.R.color.black));
        tv.setTextSize(16);
        tv.setGravity(Gravity.CENTER);
        return tv;
    }
}
