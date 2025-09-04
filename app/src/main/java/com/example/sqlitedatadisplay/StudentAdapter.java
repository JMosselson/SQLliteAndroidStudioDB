package com.example.sqlitedatadisplay;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class StudentAdapter extends ArrayAdapter<Student> {

    public StudentAdapter(@NonNull Context context, @NonNull List<Student> students) {
        super(context, 0, students);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        Student student = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_student, parent, false);
        }

        // Lookup view for data population
        TextView tvName = convertView.findViewById(R.id.textViewName);
        TextView tvSurname = convertView.findViewById(R.id.textViewSurname);
        TextView tvAge = convertView.findViewById(R.id.textViewAge);

        // Populate the data into the template view using the data object
        if (student != null) {
            tvName.setText(student.getName());
            tvSurname.setText(student.getSurname());
            tvAge.setText(String.format("Age: %d", calculateAge(student.getDateOfBirth())));
        }

        // Return the completed view to render on screen
        return convertView;
    }

    private int calculateAge(String dateOfBirth) {
        if (dateOfBirth == null || dateOfBirth.isEmpty()) {
            return 0;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            Date dobDate = sdf.parse(dateOfBirth);
            if (dobDate != null) {
                Calendar dob = Calendar.getInstance();
                dob.setTime(dobDate);

                Calendar today = Calendar.getInstance();

                int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
                if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
                    age--;
                }
                return age;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
