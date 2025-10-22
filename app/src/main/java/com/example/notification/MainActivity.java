package com.example.notification;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.notification.R;

public class MainActivity extends AppCompatActivity {
    private EditText eTNoti;
    private Intent gi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initAll();
    }

    private void initAll() {
        eTNoti = (EditText) findViewById(R.id.eTNoti);
        gi = getIntent();
        boolean clicked = gi.getBooleanExtra("notification_clicked", false);
        if (clicked) {
            Toast.makeText(this, "Notification clicked!", Toast.LENGTH_LONG).show();
        }
    }

    public void send(View view) {
        String text = eTNoti.getText().toString();
        NotificationHelper.showNotification(this, text);
    }

}