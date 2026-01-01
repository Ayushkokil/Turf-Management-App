package com.example.sportinggo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

public class contactus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactus);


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
            Intent i1 = new Intent(contactus.this, HomePage.class);
            startActivity(i1);


        }
        else if(item_id==R.id.contact)
        {
            Intent i2 = new Intent(contactus.this, contactus.class);
            startActivity(i2);

        }
        else if(item_id==R.id.logout) {
            Intent i3 = new Intent(contactus.this, HomePage.class);
            startActivity(i3);

        }
        else if(item_id==R.id.exit)
        {
            Intent i4 = new Intent(contactus.this, admin

                    .class);
            startActivity(i4);


        }
        else if(item_id==R.id.mybook)
        {
            Intent i5 = new Intent(contactus.this, HomePage.class);
            startActivity(i5);

        }
        else if(item_id==R.id.whyus)
        {
            Intent i6 = new Intent(contactus.this, WhyUs.class);
            startActivity(i6);

        }
        return super.onOptionsItemSelected(item);

    }
}