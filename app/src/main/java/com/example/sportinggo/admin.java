package com.example.sportinggo;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class admin extends AppCompatActivity {
    Button b1;
    EditText e1,e2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        b1 = (Button) findViewById(R.id.adminlog);
        e1=(EditText) findViewById(R.id.phone);
        e2=(EditText) findViewById(R.id.password);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String amob=e1.getText().toString();
                String apass=e2.getText().toString();

                if(amob.equals("8766474315") && apass.equals("tom@22"))
                {
                    Toast.makeText(admin.this,"Login Successfully",Toast.LENGTH_LONG).show();
                    Intent i = new Intent(admin.this, adminpage.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(admin.this,"Please Enter Valid Details" +
                            "",Toast.LENGTH_LONG).show();
                }


            }
        });
    }



        public boolean onCreateOptionsMenu(Menu menu)
        {
            MenuInflater m = getMenuInflater();
            m.inflate(R.menu.menubar,menu);
            return true;
//        getMenuInflater().inflate(R.menu.menubar,menu);
//        return true;
        }
        @Override
        public boolean onOptionsItemSelected(@NonNull MenuItem item)
        {
            int item_id = item.getItemId();
            if(item_id==R.id.home)
            {
                Intent i1 = new Intent(admin.this, HomePage.class);
                startActivity(i1);


            }
            else if(item_id==R.id.contact)
            {
                Intent i2 = new Intent(admin.this, contactus.class);
                startActivity(i2);

            }
            else if(R.id.logout==item_id) {
                Intent ii3 = new Intent(admin.this, Login.class);
                startActivity(ii3);

            }
            else if(item_id==R.id.exit)
            {
                Intent i4 = new Intent(admin.this, admin.class);
                startActivity(i4);


            }
            else if(item_id==R.id.mybook)
            {
                Intent i5 = new Intent(admin.this, HomePage.class);
                startActivity(i5);

            }
            else if(item_id==R.id.whyus)
            {
                Intent i6 = new Intent(admin.this, WhyUs.class);
                startActivity(i6);

            }
            return super.onOptionsItemSelected(item);

        }

    }