package com.example.expensetrackerapp;

import android.database.Cursor;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ViewFragment extends Fragment {
    RecyclerView recyclerView;
    ArrayList<Expense> list;
    ExpenseAdapter adapter;

    DatabaseHelper db;
    TextView total;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view=inflater.inflate(R.layout.fragment_view, container, false);
        recyclerView=view.findViewById(R.id.recycleView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        db=new DatabaseHelper(getContext());
        total=view.findViewById(R.id.total);
        list=new ArrayList<>();
        adapter=new ExpenseAdapter(getContext(),list);



       Cursor cursor = db.getAllExpense();
       while (cursor.moveToNext()){
           list.add(new Expense(
              cursor.getInt(0),
              cursor.getString(1),
              cursor.getString(2),
                   cursor.getString(3),
                   cursor.getString(4)
           ));
        }
        Cursor totalAmountCursor=db.getTotalAmount();
        if(totalAmountCursor.moveToFirst()){
            total.setText("Total: "+totalAmountCursor.getString(0));
        }
        recyclerView.setAdapter(adapter);

        return view;
    }
}