package com.example.practicalprep;

import android.health.connect.datatypes.ActiveCaloriesBurnedRecord;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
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

    EditText etname, etemail, etphone;
    RadioGroup rg;
    RadioButton male,female;
    Button btn;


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

        etname =findViewById(R.id.etname);
        etemail =findViewById(R.id.etemail);
        etphone =findViewById(R.id.etphone);
        rg = findViewById(R.id.radiogr);
        male = findViewById(R.id.male);
        female = findViewById(R.id.Female);
        btn = findViewById(R.id.btnregister);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etname.getText().toString();
                String email = etemail.getText().toString();
                String phone = etphone.getText().toString();

                int selectedId = rg.getCheckedRadioButtonId();

                String Gender="";

                if(selectedId != -1){
                    RadioButton selbtn = findViewById(selectedId);
                    Gender = selbtn.getText().toString();
                }

                if(name.isEmpty()){
                    Toast.makeText(MainActivity.this,"Please Enter Name",Toast.LENGTH_LONG).show();
                }
                if(email.isEmpty()){
                    Toast.makeText(MainActivity.this,"Please Enter Email",Toast.LENGTH_LONG).show();
                }
                if(phone.isEmpty()){
                    Toast.makeText(MainActivity.this,"Please Enter Phone Number",Toast.LENGTH_LONG).show();
                }

                if(Gender.isEmpty()){
                    Toast.makeText(MainActivity.this,"Please Select Gender",Toast.LENGTH_LONG).show();

                }

                LayoutInflater inflater = getLayoutInflater();
                 View  custom_toast_view = inflater.inflate(R.layout.custom_toast,null );

                    TextView toasttitle = custom_toast_view.findViewById(R.id.toasttitle);
                    TextView toastmsg = custom_toast_view.findViewById(R.id.toastmsg);

                    toasttitle.setText("Welcome" + name + "!");
                    toastmsg.setText("Email:" + email + "\nPhone:" + phone + "\nGender:" + Gender);

                    Toast customToast = new Toast(MainActivity.this);
                    customToast.setDuration(Toast.LENGTH_LONG);
                    customToast.setView(custom_toast_view);
                    customToast.show();

            }
        });


    }
}