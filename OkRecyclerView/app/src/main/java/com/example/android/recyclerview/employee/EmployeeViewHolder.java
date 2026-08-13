package com.example.android.recyclerview.employee;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.android.recyclerview.R;

public class EmployeeViewHolder extends RecyclerView.ViewHolder {
    private TextView textViewID;
    private TextView textViewName;
    private Button buttonOK;
    private Button buttonCancel;


    public EmployeeViewHolder(View itemView) {
        super(itemView);

        this.textViewID = itemView.findViewById(R.id.textView_ID);
        this.textViewName = itemView.findViewById(R.id.textView_Name);

        this.buttonOK = itemView.findViewById(R.id.buttonOK);
        this.buttonCancel = itemView.findViewById(R.id.buttonCancel);

        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //item click
            }
        });

        buttonOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //ok button click
            }
        });
    }

    public void updateItem(Employee employee) {
        this.textViewID.setText(""+ employee.getId());
        this.textViewName.setText(employee.getName());
    }
}
