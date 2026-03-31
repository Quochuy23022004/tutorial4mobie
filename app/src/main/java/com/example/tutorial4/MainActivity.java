package com.example.tutorial4;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerPizza;

    String[] pizzas = {
            "Ham and Pineapple",
            "Supreme",
            "Seafood",
            "Italian",
            "Meat Lovers"
    };

    boolean[] special = {
            false,
            true,
            true,
            false,
            false
    };

    EditText etFirst, etLast, etYear, etGender;
    Button btnAdd, btnView, btnShowSelected;
    TextView tvRecords;

    DatabaseManager db;

    RecyclerView recyclerStudents;

    ArrayList<Student> studentList = new ArrayList<>();
    ArrayList<Student> selectedStudents = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ---------- Pizza RecyclerView ----------
        recyclerPizza = findViewById(R.id.recyclerPizza);

        recyclerPizza.setLayoutManager(
                new LinearLayoutManager(this)
        );

        PizzaAdapter adapter =
                new PizzaAdapter(pizzas, special);

        recyclerPizza.setAdapter(adapter);

        // ---------- Form ----------
        etFirst = findViewById(R.id.etFirst);
        etLast = findViewById(R.id.etLast);
        etYear = findViewById(R.id.etYear);
        etGender = findViewById(R.id.etGender);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnShowSelected = findViewById(R.id.btnShowSelected);

        tvRecords = findViewById(R.id.tvRecords);

        recyclerStudents = findViewById(R.id.recyclerStudents);

        recyclerStudents.setLayoutManager(
                new LinearLayoutManager(this)
        );

        db = new DatabaseManager(this);

        // ---------- Add record ----------
        btnAdd.setOnClickListener(v -> {

            String first = etFirst.getText().toString();
            String last = etLast.getText().toString();
            int year = Integer.parseInt(etYear.getText().toString());
            String gender = etGender.getText().toString();

            db.addStudent(first, last, year, gender);

        });

        // ---------- View records ----------
        btnView.setOnClickListener(v -> {

            studentList.clear();

            Cursor cursor = db.getAllStudents();

            if(cursor.moveToFirst()){

                do{

                    Student s = new Student(
                            cursor.getString(0),
                            cursor.getString(1),
                            cursor.getString(2),
                            cursor.getString(3),
                            cursor.getString(4)
                    );

                    studentList.add(s);

                }while(cursor.moveToNext());
            }

            StudentAdapter adapterStudent =
                    new StudentAdapter(studentList, student -> {

                        selectedStudents.add(student);

                    });

            recyclerStudents.setAdapter(adapterStudent);

        });

        // ---------- Show selected students ----------
        btnShowSelected.setOnClickListener(v -> {

            String result = "";

            for(Student s : selectedStudents){

                result += s.first + " " + s.last + "\n";
            }

            tvRecords.setText(result);

        });

    }
}