package com.ultrapromini.daycount;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMonth, editTextYear;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textDayCountResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMonth = findViewById(R.id.editTextMonth);
        editTextYear = findViewById(R.id.editTextYear);
        btnCalculate = findViewById(R.id.btnCalculateDayCount);
        btnCopy = findViewById(R.id.btnCopyDayCount);
        btnShare = findViewById(R.id.btnShareDayCount);
        btnReset = findViewById(R.id.btnResetDayCount);
        resultCard = findViewById(R.id.resultCardDayCount);
        textDayCountResult = findViewById(R.id.textDayCountResult);

        resultCard.setVisibility(View.VISIBLE);
        textDayCountResult.setText("Total days will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDayCount();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateDayCount() {
        String monthStr = editTextMonth.getText().toString().trim();
        String yearStr = editTextYear.getText().toString().trim();

        if (monthStr.isEmpty() || yearStr.isEmpty()) {
            Toast.makeText(this, "Enter month and year.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int month = Integer.parseInt(monthStr);
            int year = Integer.parseInt(yearStr);

            if (month < 1 || month > 12) {
                resultText = "Month must be between 1 and 12.";
            } else if (year <= 0) {
                resultText = "Enter a valid year.";
            } else {
                Calendar cal = Calendar.getInstance();
                cal.set(Calendar.YEAR, year);
                cal.set(Calendar.MONTH, month - 1); // 0-based
                int days = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
                resultText = "Days in " + month + "/" + year + ": " + days;
            }
            textDayCountResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DayCount Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextMonth.setText("");
        editTextYear.setText("");
        resultText = "";
        textDayCountResult.setText("Total days will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}