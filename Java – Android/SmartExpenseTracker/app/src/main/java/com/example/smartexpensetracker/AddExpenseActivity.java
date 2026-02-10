package com.example.smartexpensetracker;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartexpensetracker.database.AppDatabase;
import com.example.smartexpensetracker.database.Expense;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    private EditText etAmount, etNote;
    private Spinner spinnerCategory;
    private TextView tvSelectedDate;
    private Button btnPickDate, btnSave;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnSave = findViewById(R.id.btnSave);

        calendar = Calendar.getInstance();
        updateDateLabel();

        // Setup Spinner
        String[] categories = {"Food", "Travel", "Shopping", "Bills", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);

        btnPickDate.setOnClickListener(v -> {
            new DatePickerDialog(AddExpenseActivity.this, (view, year, month, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                updateDateLabel();
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSave.setOnClickListener(v -> saveExpense());
    }

    private void updateDateLabel() {
        String myFormat = "yyyy-MM-dd";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        tvSelectedDate.setText(sdf.format(calendar.getTime()));
    }

    private void saveExpense() {
        String amountStr = etAmount.getText().toString();
        String note = etNote.getText().toString();
        String category = spinnerCategory.getSelectedItem().toString();
        String date = tvSelectedDate.getText().toString();

        if (amountStr.isEmpty()) {
            etAmount.setError("Please enter amount");
            return;
        }

        double amount = Double.parseDouble(amountStr);

        Expense expense = new Expense(amount, category, date, note);
        AppDatabase.getDbInstance(this.getApplicationContext()).expenseDao().insert(expense);

        Toast.makeText(this, "Expense Added!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
