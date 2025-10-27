package com.example.munchableappnew.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.example.munchableappnew.R;

public class DeliveryMaps extends AppCompatActivity {


    private String urlToload= "https://www.google.com/maps/@2.9181849,101.7616075,15z/data=!4m5!7m4!1m2!1s106836002112039740004!2sChZ0R2U1RU9NVVE2Yll3MkF1Y0Y3TkpBEggHBg7_iAqj1g%3D%3D!2e2?hl=en&entry=ttu";
    private WebView nWebView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_maps);

        nWebView = findViewById(R.id.webview1);

        nWebView.loadUrl(urlToload);

        nWebView.setWebViewClient(new WebViewClient());
        nWebView.getSettings().setJavaScriptEnabled(true);

    }
    public void onBackPressed() {
        if (nWebView.canGoBack()) {
            nWebView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}