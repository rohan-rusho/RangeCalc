package com.fresh.fozomi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFuelLiters, editTextMileage;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textRangeResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFuelLiters = findViewById(R.id.editTextFuelLiters);
        editTextMileage = findViewById(R.id.editTextMileage);
        btnCalc = findViewById(R.id.btnCalculateRange);
        btnCopy = findViewById(R.id.btnCopyRange);
        btnShare = findViewById(R.id.btnShareRange);
        btnReset = findViewById(R.id.btnResetRange);
        resultCard = findViewById(R.id.resultCardRangeCalc);
        textRangeResult = findViewById(R.id.textRangeResult);

        resultCard.setVisibility(View.VISIBLE);
        textRangeResult.setText("Max distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateRange();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateRange() {
        String litersStr = editTextFuelLiters.getText().toString().trim();
        String mileageStr = editTextMileage.getText().toString().trim();

        if (litersStr.isEmpty() || mileageStr.isEmpty()) {
            Toast.makeText(this, "Enter both fuel and mileage.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double fuel = Double.parseDouble(litersStr);
            double mileage = Double.parseDouble(mileageStr);

            if (fuel <= 0 || mileage <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double maxDistance = fuel * mileage;
            resultText = "Max distance: " + format.format(maxDistance) + " km";
            textRangeResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("RangeCalc Result", resultText);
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
        editTextFuelLiters.setText("");
        editTextMileage.setText("");
        resultText = "";
        textRangeResult.setText("Max distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}