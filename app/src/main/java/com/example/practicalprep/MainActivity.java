package com.example.practicalprep;

import android.health.connect.datatypes.ActiveCaloriesBurnedRecord;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    Button btn;
    RadioButton rb1,rb2;
    RadioGroup rg;
    CheckBox check1,check2;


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

        btn = findViewById(R.id.submit);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rg = findViewById(R.id.rggroup);
        check1 = findViewById(R.id.check1);
        check2 = findViewById(R.id.check2);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    String result = "";

                    if(check1.isChecked()){
                        result += "Vada Pav\n";
                    }
                    if(check2.isChecked()){
                        result += "Mandi\n";
                    }


                    int selectedId = rg.getCheckedRadioButtonId();
                    RadioButton selectedradio = findViewById(selectedId);

                    if(selectedradio != null){
                        result += selectedradio.getText();
                    }
                    Toast.makeText(MainActivity.this, result, Toast.LENGTH_SHORT).show();



            }
        });


    }
}