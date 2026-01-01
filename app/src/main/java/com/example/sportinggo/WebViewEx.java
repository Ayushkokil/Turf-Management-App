package com.example.sportinggo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;

public class WebViewEx extends AppCompatActivity {
    WebView webv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view_ex);
        webv= (WebView) findViewById(R.id.webv);
        webv.loadUrl("https://maps.app.goo.gl/5w4ueFGKnHnrJgzs9");
        //webv.getSettings().setJavaScriptEnabled();

    }
}