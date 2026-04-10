package com.example.practicalprep;

import android.content.Context;
import android.content.Intent;
import android.health.connect.datatypes.ActiveCaloriesBurnedRecord;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.provider.Settings;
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


    Button wifion,wifioff,wifiCheck;

    WifiManager wifiManager;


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
                wifion = findViewById(R.id.wifiON);
                wifioff = findViewById(R.id.wifioff);
                wifiCheck = findViewById(R.id.wificheck);
                wifiManager = (WifiManager) getSystemService(Context.WIFI_SERVICE);

                wifion.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        if(wifiManager.isWifiEnabled()){
                            Toast.makeText(MainActivity.this,"The WiFi is Already Up",Toast.LENGTH_LONG).show();
                        }else{
                            startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));

                        }
                    }
                });

                wifioff.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                            if(!wifiManager.isWifiEnabled()){
                                Toast.makeText(MainActivity.this,"The WiFi is Aleardy Down",Toast.LENGTH_LONG).show();
                            }else{

                                startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));
                            }

                    }
                });

                wifiCheck.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                         if(wifiManager.isWifiEnabled()){
                             Toast.makeText(MainActivity.this,"The WiFi is UP",Toast.LENGTH_LONG).show();
                         }else{
                             Toast.makeText(MainActivity.this,"The WiFi is Down",Toast.LENGTH_LONG).show();
                         }
                    }
                });


    }
}