package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements Runnable {

    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        handler = new Handler();

        handler.postDelayed(this, 2500);
    }

    @Override
    public void run() {

        Intent intent = new Intent(
                MainActivity.this,
                Tela02.class
        );

        startActivity(intent);

        finish();
    }

    @Override
    protected void onDestroy() {

        if (handler != null) {
            handler.removeCallbacks(this);
        }

        super.onDestroy();
    }
}