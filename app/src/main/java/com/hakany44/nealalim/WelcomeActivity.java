package com.hakany44.nealalim;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        checkNewDay();

        Button btnMakeList = findViewById(R.id.btnMakeList);
        btnMakeList.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void checkNewDay() {
        SharedPreferences prefs = getSharedPreferences("NeAlalimPrefs", MODE_PRIVATE);
        String lastDate = prefs.getString("last_opened_date", "");
        
        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        if (!currentDate.equals(lastDate)) {
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            dbHelper.deleteCompletedItems();
            
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("last_opened_date", currentDate);
            editor.apply();
        }
    }
}
