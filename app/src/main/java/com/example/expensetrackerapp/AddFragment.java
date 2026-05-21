package com.example.expensetrackerapp;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Calendar;

public class AddFragment extends Fragment {

    Button btn;
    DatabaseHelper db;
    EditText title, amount, category, date;

    public AddFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add, container, false);

        title = view.findViewById(R.id.etTitle);
        amount = view.findViewById(R.id.etAmount);
        category = view.findViewById(R.id.etCategory);
        date = view.findViewById(R.id.etDate);
        btn = view.findViewById(R.id.save);

        db = new DatabaseHelper(getContext());

        // Date calendar picker
        date.setFocusable(false);
        date.setClickable(true);

        date.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    getContext(),
                    (view1, selectedYear, selectedMonth, selectedDay) -> {
                        String selectedDate = selectedDay + "-" + (selectedMonth + 1) + "-" + selectedYear;
                        date.setText(selectedDate);
                    },
                    year,
                    month,
                    day
            );

            dialog.show();
        });

        btn.setOnClickListener(v -> {

            String titleText = title.getText().toString().trim();
            String amountText = amount.getText().toString().trim();
            String categoryText = category.getText().toString().trim();
            String dateText = date.getText().toString().trim();

            if (titleText.isEmpty() || amountText.isEmpty() || categoryText.isEmpty() || dateText.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean result = db.insertExpense(titleText, amountText, categoryText, dateText);

            if (result) {
                Toast.makeText(getContext(), "Data Saved", Toast.LENGTH_SHORT).show();

                title.setText("");
                amount.setText("");
                category.setText("");
                date.setText("");

            } else {
                Toast.makeText(getContext(), "Data Not Saved", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}