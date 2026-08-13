package com.example.android.recyclerview.student;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android.recyclerview.R;

import java.util.List;

public class StudentAdapter extends
        RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private final List<Student> mStudentList;
    private final LayoutInflater mInflater;

    public class StudentViewHolder extends RecyclerView.ViewHolder{
        public TextView studentInfo;

        public StudentViewHolder(final View itemView) {
            super(itemView);

            studentInfo = itemView.findViewById(R.id.word);
            studentInfo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Toast.makeText(itemView.getContext(),
                            studentInfo.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    public StudentAdapter(Context context, List<Student> studentList) {
        mInflater = LayoutInflater.from(context);
        this.mStudentList = studentList;
    }

    @Override
    public StudentViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // Inflate an item view.
        View mItemView = mInflater.inflate(
                R.layout.studentlist_item, parent, false);

        return new StudentViewHolder(mItemView);
    }

    @Override
    public void onBindViewHolder(StudentViewHolder holder, int position) {
        // Retrieve the data for that position.
        String mCurrent = mStudentList.get(position).toString();
        // Add the data to the view holder.
        //holder.wordItemView.setText(mCurrent);
        //Toast.makeText(null, mCurrent, Toast.LENGTH_LONG).show();
        holder.studentInfo.setText(mCurrent);
    }

    @Override
    public int getItemCount() {
        return mStudentList.size();
    }
}
