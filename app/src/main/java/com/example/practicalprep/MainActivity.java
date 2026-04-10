package com.example.practicalprep;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView t1;
    Button btnstart,btnreset;
    CountDownTimer timer;
    boolean timerrunning = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        t1 = findViewById(R.id.timer);
        btnstart = findViewById(R.id.start);
        btnreset = findViewById(R.id.reset);

            btnstart.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if(timerrunning){

                    }
                    int currenttime = Integer.parseInt(t1.getText().toString());

                    if(currenttime == 0){
                        Toast.makeText(MainActivity.this,"Press Reset First",Toast.LENGTH_LONG).show();
                    }

                    startTimer(currenttime);
                }
            });

            btnreset.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(timer != null){
                        timer.cancel();
                        timerrunning = false;
                        t1.setText("10");
                    }
                }
            });
    }
    private void startTimer(int sec){
        timerrunning = true;

        timer = new CountDownTimer(sec * 1000,1000) {
            @Override
            public void onFinish() {
                timerrunning = false;
                t1.setText("0");
                Toast.makeText(MainActivity.this,"Timer Finished",Toast.LENGTH_LONG).show();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                long secleft = millisUntilFinished / 1000;
                t1.setText(String.valueOf(secleft));
            }
        }.start();
    }
}

