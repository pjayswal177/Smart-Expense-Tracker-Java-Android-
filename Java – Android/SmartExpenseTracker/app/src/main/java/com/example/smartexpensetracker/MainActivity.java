package com.example.smartexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartexpensetracker.database.AppDatabase;
import com.example.smartexpensetracker.database.Expense;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ExpensesAdapter adapter;
    private TextView tvTotalExpense, tvEmpty;
    private FloatingActionButton fabAdd;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        tvTotalExpense = findViewById(R.id.tvTotalExpense);
        tvEmpty = findViewById(R.id.tvEmpty);
        fabAdd = findViewById(R.id.fabAdd);

        db = AppDatabase.getDbInstance(this.getApplicationContext());

        initRecyclerView();

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddExpenseActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadExpenses();
    }

    private void initRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Initialize with empty list, will be updated in loadExpenses
        adapter = new ExpensesAdapter(db.expenseDao().getAllExpenses());
        recyclerView.setAdapter(adapter);
    }

    private void loadExpenses() {
        List<Expense> expenseList = db.expenseDao().getAllExpenses();
        adapter.setExpenseList(expenseList);

        if (expenseList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }

        double total = db.expenseDao().getTotalExpense();
        tvTotalExpense.setText("Total: ₹" + total);
    }
}
