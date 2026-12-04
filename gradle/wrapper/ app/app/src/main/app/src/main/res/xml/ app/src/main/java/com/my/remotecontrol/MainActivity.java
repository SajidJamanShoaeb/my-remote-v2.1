package com.my.remotecontrol;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        Button permBtn = new Button(this);
        permBtn.setText("1. Grant Camera & SMS Permissions");
        permBtn.setOnClickListener(v -> ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.CAMERA, Manifest.permission.READ_SMS, Manifest.permission.SEND_SMS}, 101));

        Button accBtn = new Button(this);
        accBtn.setText("2. Enable Accessibility Service");
        accBtn.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        layout.addView(permBtn);
        layout.addView(accBtn);
        setContentView(layout);
    }
}
