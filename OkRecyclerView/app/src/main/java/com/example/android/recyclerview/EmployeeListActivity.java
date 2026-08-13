package com.example.android.recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android.recyclerview.employee.EmployeeAdapter;
import com.example.android.recyclerview.employee.EmployeeRepository;

public class EmployeeListActivity extends AppCompatActivity {
    private RecyclerView recyclerViewEmployeeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_list);

        this.recyclerViewEmployeeList = findViewById(R.id.recyclerView_EmployeeList);

        EmployeeAdapter adapter = new EmployeeAdapter(this,
                EmployeeRepository.getEmployees());
        this.recyclerViewEmployeeList.setAdapter(adapter);

        this.recyclerViewEmployeeList.setLayoutManager(new LinearLayoutManager(this));
    }
}