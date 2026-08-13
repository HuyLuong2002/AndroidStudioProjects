package com.example.android.recyclerview.employee;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android.recyclerview.R;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeViewHolder> {
    private List<Employee> data;
    private LayoutInflater inflater;

    public EmployeeAdapter(Context context, @NotNull List<Employee> data){
        this.data = data;

        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public EmployeeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(
                R.layout.employee_item, parent, false);

        return new EmployeeViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(EmployeeViewHolder holder, int position) {
        Employee employee = this.data.get(position);

        holder.updateItem(employee);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
