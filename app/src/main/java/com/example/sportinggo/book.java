package com.example.sportinggo;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ViewFlipper;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;


public class book extends AppCompatActivity {

    Button b1;

    ViewFlipper v_flipper;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_book);
        b1 = (Button) findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i2= new Intent(book.this,date.class);
                startActivity(i2);
            }
        });

        int images[]={R.drawable.s1,R.drawable.s2,R.drawable.s3};
        v_flipper = findViewById(R.id.v_flipper);
        for (int image:images)
        {
            flipperImages(image);
        }
    }
    public void flipperImages(int images)
    {
        ImageView imageView = new ImageView(this);
        imageView.setBackgroundResource(images);
        v_flipper.addView(imageView);
        v_flipper.setFlipInterval(4000);
        v_flipper.setAutoStart(true);

        //animation
        v_flipper.setInAnimation(this, android.R.anim.slide_out_right);
        v_flipper.setInAnimation(this, android.R.anim.slide_in_left);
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
            Intent i1 = new Intent(book.this, HomePage.class);
            startActivity(i1);


        }
        else if(item_id==R.id.contact)
        {
            Intent i2 = new Intent(book.this, contactus.class);
            startActivity(i2);

        }
        else if(R.id.logout==item_id) {
            Intent ii3 = new Intent(book.this, Login.class);
            startActivity(ii3);

        }
        else if(item_id==R.id.exit)
        {
            Intent i4 = new Intent(book.this, exit.class);
            startActivity(i4);


        }
        else if(item_id==R.id.mybook)
        {
            Intent i5 = new Intent(book.this, HomePage.class);
            startActivity(i5);

        }
        else if(item_id==R.id.whyus)
        {
            Intent i6 = new Intent(book.this, WhyUs.class);
            startActivity(i6);

        }
        return super.onOptionsItemSelected(item);

    }

}