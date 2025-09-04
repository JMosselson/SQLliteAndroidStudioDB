package com.example.sqlitedatadisplay;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextSurname, editTextDob;
    private Button buttonAdd;
    private ListView listViewStudents;
    private DatabaseHelper db;
    private StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        editTextName = findViewById(R.id.editTextName);
        editTextSurname = findViewById(R.id.editTextSurname);
        editTextDob = findViewById(R.id.editTextDob);
        buttonAdd = findViewById(R.id.buttonAdd);
        listViewStudents = findViewById(R.id.listViewStudents);

        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addStudent();
            }
        });

        loadStudents();
    }

    private void addStudent() {
        String name = editTextName.getText().toString().trim();
        String surname = editTextSurname.getText().toString().trim();
        String dob = editTextDob.getText().toString().trim(); // Expecting YYYY-MM-DD format

        if (name.isEmpty() || surname.isEmpty() || dob.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Simple validation for DOB format
        if (!dob.matches("\\d{4}-\\d{2}-\\d{2}")) {
            Toast.makeText(this, "Please enter DOB in YYYY-MM-DD format", Toast.LENGTH_SHORT).show();
            return;
        }

        db.addStudent(new Student(name, surname, dob));
        Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show();

        // Clear input fields
        editTextName.setText("");
        editTextSurname.setText("");
        editTextDob.setText("");

        // Refresh the list
        loadStudents();
    }

    private void loadStudents() {
        List<Student> students = db.getAllStudents();
        adapter = new StudentAdapter(this, students);
        listViewStudents.setAdapter(adapter);
    }
}
