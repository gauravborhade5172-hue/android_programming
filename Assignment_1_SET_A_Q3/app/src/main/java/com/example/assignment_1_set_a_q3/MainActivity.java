package com.example.assignment_1_set_a_q3;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtAppName, txtPackage, txtVersion, txtApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtAppName = findViewById(R.id.txtAppName);
        txtPackage = findViewById(R.id.txtPackage);
        txtVersion = findViewById(R.id.txtVersion);
        txtApi = findViewById(R.id.txtApi);

        txtAppName.setText("Application Name : DeviceInfoApp");

        txtPackage.setText("Package Name : " + getPackageName());

        txtVersion.setText("Android Version : " + Build.VERSION.RELEASE);

        txtApi.setText("API Level : " + Build.VERSION.SDK_INT);
    }
}