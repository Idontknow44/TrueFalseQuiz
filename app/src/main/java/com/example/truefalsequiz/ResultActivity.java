package com.example.truefalsequiz;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout main = findViewById(R.id.main);

        TextView tvResult = findViewById(R.id.tvResult);
        TextView tvExplanation = findViewById(R.id.tvExplanation);

        Button btnBack = findViewById(R.id.btnBack);


        boolean isCorrect = getIntent().getBooleanExtra("isCorrect", false);

        String explanation = getIntent().getStringExtra("explanation");

        int questionNum = getIntent().getIntExtra("questionNum", 1);


        if (isCorrect) {
            tvResult.setText("good job!");
            main.setBackgroundColor(getColor(R.color.green));
        } else {
            tvResult.setText("it's basic math");
            main.setBackgroundColor(getColor(R.color.red));
        }

        tvExplanation.setText(explanation);

        if (questionNum == 1 && isCorrect)
            btnBack.setText(("Next Question"));
        else
            btnBack.setText(("Back"));

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (questionNum == 1 && isCorrect) {
                    Intent intent = new Intent(ResultActivity.this, SecondQuestionActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    finish();
                }
            }
        });
    }
}