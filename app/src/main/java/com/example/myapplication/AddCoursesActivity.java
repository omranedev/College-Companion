package com.example.myapplication;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddCoursesActivity extends AppCompatActivity {

    ImageView ivAddCoursesCourseImage;
    EditText etAddCourseCourseName,etAddCourseCoursePrice,etAddCourseCourseDuration;

    AppCompatButton acbtnAddCoursesAddCourse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_courses);
        ivAddCoursesCourseImage = findViewById(R.id.ivAddCoursesCourseImage);
        etAddCourseCourseName = findViewById(R.id.etAddCourseCourseName);
        etAddCourseCoursePrice = findViewById(R.id.etAddCourseCoursePrice);
        etAddCourseCourseDuration = findViewById(R.id.etAddCourseCourseDuration);
        acbtnAddCoursesAddCourse = findViewById(R.id.acbtnAddCoursesAddCourse);



    }
}