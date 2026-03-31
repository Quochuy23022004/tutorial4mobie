package com.example.tutorial4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder>{

    ArrayList<Student> list;
    OnStudentLongClick listener;

    public interface OnStudentLongClick{
        void onLongClick(Student student);
    }

    public StudentAdapter(ArrayList<Student> list, OnStudentLongClick listener){
        this.list = list;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvStudent;

        public ViewHolder(View view){
            super(view);
            tvStudent = view.findViewById(R.id.tvStudent);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.student_row, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position){

        Student s = list.get(position);

        String text = s.id + " "
                + s.first + " "
                + s.last + " "
                + s.year + " "
                + s.gender;

        holder.tvStudent.setText(text);

        holder.itemView.setOnLongClickListener(v -> {

            listener.onLongClick(s);

            return true;
        });
    }

    @Override
    public int getItemCount(){
        return list.size();
    }
}