package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button add;
    Button send;
    EditText input;

    int num1 = 0;
    int num2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        add = findViewById(R.id.add);
        send = findViewById(R.id.send);
        input = findViewById(R.id.input);

    }


    public void adding(View view) {
        num2 = Integer.parseInt(input.getText().toString());
        num1 += num2;
        input.setText("");

    }

    public void put(View view) {
        Intent slave = new Intent(this, answer.class);
        slave.putExtra("kuku", num1);
        startActivity(slave);

    }

    public void mulling(View view) {
        num2 = Integer.parseInt(input.getText().toString());
        num1 *= num2;
        input.setText("");
    }

    public void subbing(View view) {
        num2 = Integer.parseInt(input.getText().toString());
        num1 -= num2;
        input.setText("");
    }

    public void divining(View view) {
        num2 = Integer.parseInt(input.getText().toString());
        num1 /= num2;
        input.setText("");
    }

    public void clear(View view) {
        input.setText("");
        num1 = 0;
    }
}