package com.llm007.checkin;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }

        ReminderScheduler.scheduleNext(this);

        Button test = findViewById(R.id.btnTestNotify);
        test.setOnClickListener(v -> {
            new ReminderReceiver().onReceive(this, null);
            Toast.makeText(this, "已测试提醒", Toast.LENGTH_SHORT).show();
        });

        Button enable = findViewById(R.id.btnEnableReminder);
        enable.setOnClickListener(v -> {
            ReminderScheduler.scheduleNext(this);
            Toast.makeText(this, "已设置每天22:30提醒", Toast.LENGTH_SHORT).show();
        });
    }
}
