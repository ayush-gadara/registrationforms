package com.example.registrationforms;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ShowDataActivity extends AppCompatActivity {

    TextView tvName,tvMobile,tvCity,tvCourse,tvGender,tvSkill,tvHostel,tvDate,tvTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_data);

        tvName=findViewById(R.id.tvName);
        tvMobile=findViewById(R.id.tvMobile);
        tvCity=findViewById(R.id.tvCity);
        tvCourse=findViewById(R.id.tvCourse);
        tvGender=findViewById(R.id.tvGender);
        tvSkill=findViewById(R.id.tvSkill);
        tvHostel=findViewById(R.id.tvHostel);
        tvDate=findViewById(R.id.tvDate);
        tvTime=findViewById(R.id.tvTime);

        tvName.setText("Name: "+getIntent().getStringExtra("name"));
        tvMobile.setText("Mobile: "+getIntent().getStringExtra("mobile"));
        tvCity.setText("City: "+getIntent().getStringExtra("city"));
        tvCourse.setText("Course: "+getIntent().getStringExtra("course"));
        tvGender.setText("Gender: "+getIntent().getStringExtra("gender"));
        tvSkill.setText("Skill: "+getIntent().getStringExtra("skill"));
        tvHostel.setText("Hostel:"+getIntent().getStringExtra("hostel"));
        tvDate.setText("Date: "+getIntent().getStringExtra("date"));
        tvTime.setText("Time: "+getIntent().getStringExtra("time"));

    }
}