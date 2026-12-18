package com.emailflow.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.JavascriptInterface;
import android.content.Intent;
import android.net.Uri;
import android.app.AlertDialog;

public class MainActivity extends Activity {
    private WebView web;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        web.addJavascriptInterface(new Bridge(), "NativeEmail");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    private class Bridge {
        @JavascriptInterface
        public void openDraft(String recipient, String subject, String body) {
            runOnUiThread(() -> {
                Uri uri = Uri.parse("mailto:" + Uri.encode(recipient)
                    + "?subject=" + Uri.encode(subject == null ? "" : subject)
                    + "&body=" + Uri.encode(body == null ? "" : body));
                Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
                try {
                    startActivity(Intent.createChooser(intent, "Choose email app"));
                } catch (Exception e) {
                    new AlertDialog.Builder(MainActivity.this)
                        .setMessage("No email app is installed.")
                        .setPositiveButton("OK", null).show();
                }
            });
        }
    }
}
