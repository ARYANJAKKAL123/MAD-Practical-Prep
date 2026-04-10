package com.example.practicalprep;

import android.os.Bundle;
    import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class second extends AppCompatActivity {

    TextView tv;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);

        tv = findViewById(R.id.secondtv);

        String recievedata = getIntent().getStringExtra("PASSED_DATA");

        if (recievedata != null && !recievedata.isEmpty()) {
            tv.setText("Received: " + recievedata);
        } else {
            tv.setText("No Data Received");
        }
    }
}
