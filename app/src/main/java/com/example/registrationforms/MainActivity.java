package com.example.registrationforms;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextClock;
import android.widget.TimePicker;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtName,edtMobile;
    AutoCompleteTextView actCity;

    Spinner spCourse;

    CheckBox cbJava,cbPython;

    ToggleButton tbHostal;

    RadioGroup rgGender;

    DatePicker datePicker;

    TimePicker timePicker;

    ProgressBar pbProgress;

    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName =findViewById(R.id.edtName);
        edtMobile=findViewById(R.id.edtMobile);
        actCity=findViewById(R.id.actCity);
        btnSubmit=findViewById(R.id.btnSubmit);
        spCourse=findViewById(R.id.spCourse);
        rgGender=findViewById(R.id.rgGender);
        cbJava=findViewById(R.id.cbJava);
        cbPython=findViewById(R.id.cbPython);
        tbHostal=findViewById(R.id.tbHostal);
        timePicker = findViewById(R.id.timePicker);
        pbProgress = findViewById(R.id.pbProgress);
        datePicker=findViewById(R.id.datePicker);







        String[] City= {"Rajkot","Jamnager","Morbi"};
        ArrayAdapter<String> CityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,City);
        actCity.setAdapter(CityAdapter);

        String[] Course={"BSCIT","BCA","MBA","MCA"};
        ArrayAdapter<String> CourseAdapter =new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,Course);
        spCourse.setAdapter(CourseAdapter);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = edtName.getText().toString();
                String mobile = edtMobile.getText().toString();
                String city = actCity.getText().toString();
                String course = spCourse.getSelectedItem().toString();

                pbProgress.setVisibility(View.VISIBLE);
                pbProgress.setVisibility(View.GONE);

                int genderID=rgGender.getCheckedRadioButtonId();
                String gender = "";
                if (genderID == R.id.rbMale)
                    gender = "Male";
                else if(genderID == R.id.rbFemale)
                    gender = "Female";
                String skills = "";
                if(cbJava.isChecked()) skills += "Java";
                if(cbPython.isChecked()) skills += "Python";

                String hostel = tbHostal.isChecked() ? "Yes" : "No";

                int day = datePicker.getDayOfMonth();
                int month = datePicker.getMonth() + 1;
                int year = datePicker.getYear();

                String date = day +"/" + month + "/" + year;

                int hour = timePicker.getHour();
                int minute = timePicker.getMinute();

                String time = hour +":"+minute;

                Intent intent = new Intent(MainActivity.this,ShowDataActivity.class);
                intent.putExtra( "name",name);
                intent.putExtra( "mobile",mobile);
                intent.putExtra( "city",city);
                intent.putExtra( "course",course);
                intent.putExtra( "gender",gender);
                intent.putExtra( "skill",skills);
                intent.putExtra( "hostel",hostel);
                intent.putExtra( "date",date);
                intent.putExtra( "time",time);


                startActivity(intent);
                Toast.makeText(MainActivity.this, "Submit", Toast.LENGTH_SHORT).show();
            }
        });

    }
}