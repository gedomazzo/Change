package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class answer extends AppCompatActivity {

    TextView ans;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_answer);

        ans = findViewById(R.id.ans);
        Intent master = getIntent();
        int x = master.getIntExtra("kuku", 0);
        ans.setText(String.valueOf(x));
    }

    public void back(View view) {
        finish();
    }
}