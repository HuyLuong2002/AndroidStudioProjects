package com.example.android.recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android.recyclerview.student.Student;
import com.example.android.recyclerview.student.StudentAdapter;

import java.util.LinkedList;
import java.util.List;

public class StudentActivity extends AppCompatActivity {

    private RecyclerView mRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        mRecyclerView = findViewById(R.id.recyclerView_ListOfWords);
        mRecyclerView.setAdapter(new StudentAdapter(this, getStudents()));
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private List<Student> getStudents(){
        //init Data
        LinkedList<Student> students = new LinkedList<Student>();
        for(int i = 0; i < 20; i++){
            students.add(new Student(i + 1, "Student Name " + i));
        }
        return students;
    }
}