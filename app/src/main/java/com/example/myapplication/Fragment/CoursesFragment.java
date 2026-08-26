package com.example.myapplication.Fragment;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.AddCoursesActivity;
import com.example.myapplication.Common.Urls;
import com.example.myapplication.Pojo.CoursePojo;
import com.example.myapplication.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;

public class CoursesFragment extends Fragment {

    RecyclerView CoursesCourseList;
    FloatingActionButton fabCoursesAddCourse;
    SearchView svCoursesSearchCourses;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_courses, container, false);
        Toast.makeText(getActivity(), "Courses Fragment Open", Toast.LENGTH_SHORT).show();

        CoursesCourseList = view.findViewById(R.id.CoursesCourseList);
        fabCoursesAddCourse = view.findViewById(R.id.fabCoursesAddCourse);
        svCoursesSearchCourses = view.findViewById(R.id.svCoursesSearchCourses);


        fabCoursesAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), AddCoursesActivity.class);
                startActivity(i);
            }
        });
     return view;
    }
}