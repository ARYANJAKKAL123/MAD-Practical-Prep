package com.example.practicalprep;

import android.health.connect.datatypes.ActiveCaloriesBurnedRecord;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {


    TextView gendertext,hobbiestext;
    RadioGroup rggroup;
    RadioButton rgmale,rgfemale;
    CheckBox chksp,chkch,chkm;
    Button btnshow,count;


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

        gendertext = findViewById(R.id.gender);
        hobbiestext = findViewById(R.id.h);
        rggroup = findViewById(R.id.rrgender);
        rgmale = findViewById(R.id.rgmale);
        rgfemale = findViewById(R.id.rgfemale);
        chksp = findViewById(R.id.sport);
        chkch = findViewById(R.id.chess);
        chkm = findViewById(R.id.music);
        btnshow =findViewById(R.id.show);
        count = findViewById(R.id.count);

        btnshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Selected = "Selected:";
                if(rgmale.isChecked()){
                    Selected += "Male";
                }
                if(rgfemale.isChecked()){
                    Selected += "Female";
                }

                if(chkch.isChecked()){
                    Selected += "Chess";
                }
                if(chkm.isChecked()){
                    Selected += "Music";
                }
                if (chksp.isChecked()){
                    Selected += "Sports";
                }
                Toast.makeText(MainActivity.this,Selected,Toast.LENGTH_LONG).show();
            }

        });

        count.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int c = 0;
                if(chksp.isChecked()){
                    c++;
                }
                if(chkch.isChecked()) { 
                    c++;
                }                                                                                           
                if(chkm.isChecked()){
                    c++;
                }
                Toast.makeText(MainActivity.this,"Total selcted:" +c,Toast.LENGTH_LONG).show();
            }
        });


    }
}