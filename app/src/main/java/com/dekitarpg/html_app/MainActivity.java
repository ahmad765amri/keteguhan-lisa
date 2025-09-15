package com.dekitarpg.html_app;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
public class MainActivity extends AppCompatActivity {
    private WebView view;

    private JSInt js_interface = new JSInt();


    public class JSInt {

        private boolean can_go_back = true;
        private boolean was_back_pressed = false;


        @JavascriptInterface
        public boolean setCanGoBack(boolean cangoback) {
            can_go_back = cangoback;
            return can_go_back;
        }


        @JavascriptInterface
        public boolean wasBackButtonPressed() {
            boolean was_it = was_back_pressed;
            was_back_pressed = false;
            return was_it;
        }

        @JavascriptInterface
        public void popToast(String text) {
            Context context = getApplicationContext();
            Toast toast = Toast.makeText(context, text, Toast.LENGTH_SHORT);
            toast.show();
        }

        @JavascriptInterface
        public void vibrate(int ms) {
            Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE));
            } else {
                vibrator.vibrate(ms);
            }
        }

        @JavascriptInterface
        public void forceExitApp(){
            finish();
            System.exit(0);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        view = findViewById(R.id.web_view);

        WebSettings settings = view.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        settings.setAllowUniversalAccessFromFileURLs(true);


        view.setWebContentsDebuggingEnabled(true);

        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);


        view.addJavascriptInterface(js_interface,"android");


        view.setWebViewClient(new WebViewClient());
        view.loadUrl("file:///android_asset/index.html");
    }


    @Override
    public void onBackPressed() {

        js_interface.was_back_pressed = true;

        if (view != null && view.isFocused()) {

            if (js_interface.can_go_back) {
                super.onBackPressed();
            }
        } else {

            super.onBackPressed();
        }
    }
}
