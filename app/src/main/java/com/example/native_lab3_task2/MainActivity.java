package com.example.native_lab3_task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private Button btnHello;
    private TextView txtResult;
    int count =0;
    TextView txtClicks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtClicks = findViewById(R.id.txtClick);

        //Link UI objects
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        txtResult = findViewById(R.id.txtResult);

        //Add Java event listener
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();

                if(name.isEmpty()){
                    Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                }else{
                    txtResult.setText("Hello " + name +"!");
                }
            }
        });
    }
    public void countClick(View view) {
        count++;
        txtClicks.setText("Clicks: " + count);

        if (count == 5){
            Toast.makeText(this, "You have clicked 5 times!", Toast.LENGTH_SHORT).show();
        }
    }
    }