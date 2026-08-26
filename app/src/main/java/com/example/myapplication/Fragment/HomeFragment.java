package com.example.myapplication.Fragment;



import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.myapplication.ClassesActivity;
import com.example.myapplication.ContactUsActivity;

import com.example.myapplication.NoticesActivity;
import com.example.myapplication.QRCodeScannerActivity;
import com.example.myapplication.Pojo.CoursePojo;
import com.example.myapplication.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment
{
    MaterialCardView cardAttendance, cardNotes, cardResults, cardTimetable;
    View homeClassestvViewAll, homeNoticestvViewAll, homeContactstvViewAll;
    EditText etSearch;
    ImageSlider imageSlider;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        Toast.makeText(getActivity(), "Home Fragment Open", Toast.LENGTH_SHORT).show();

        etSearch = view.findViewById(R.id.etSearch);
        cardAttendance = view.findViewById(R.id.cardAttendance);
        cardNotes = view.findViewById(R.id.cardNotes);
        cardResults = view.findViewById(R.id.cardResults);
        cardTimetable = view.findViewById(R.id.cardTimetable);
        homeClassestvViewAll = view.findViewById(R.id.homeClassestvViewAll);
        homeNoticestvViewAll = view.findViewById(R.id.homeNoticestvViewAll);
        homeContactstvViewAll = view.findViewById(R.id.homeContactstvViewAll);
        imageSlider = view.findViewById(R.id.ishomeImageSlider);
        ArrayList<SlideModel> slideModelArrayList = new ArrayList<>();


        slideModelArrayList.add(new SlideModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRTZI6sBJwActbJdNfYm6jU7S9_Fub416Sh8jBe365QOE2wi835wObWvZ8Q&s=10",
                "Welcome to Government Polytechnic Gondia",
                ScaleTypes.CENTER_CROP));


        slideModelArrayList.add(new SlideModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRJmttlObXgpWlvAbrnU1-h6t1jitzu9BNZ5cDM5J-3Ww&s=10"
                , "Computer Lab", ScaleTypes.CENTER_CROP));

        slideModelArrayList.add(new SlideModel(R.drawable.library,
                "Library", ScaleTypes.CENTER_CROP));

        slideModelArrayList.add((new SlideModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSOQgnL9V6aW4WiOab0QJPyYTGqFU5rcbvw4qHwmSaIbA&s=10",
                "Digital Classroom", ScaleTypes.CENTER_CROP)));

        slideModelArrayList.add(new SlideModel(R.drawable.graduation,
                "Graduation Ceremony", ScaleTypes.CENTER_CROP));

        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.CUBE_IN);

        imageSlider.setItemClickListener(new ItemClickListener() {
            @Override
            public void onItemSelected(int position) {

                Intent intent = new Intent(getActivity(), ContactUsActivity.class);
                startActivity(intent);

            }

            @Override
            public void doubleClick(int position) {

            }
        });

        cardAttendance.setOnClickListener(v -> {

            Intent intent = new Intent(getActivity(), QRCodeScannerActivity.class);
            startActivity(intent);

        });
        cardNotes.setOnClickListener(v -> {

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.homeFrameLayout, new QRScannerFragment())
                    .commit();

        });
        cardResults.setOnClickListener(v -> {

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.homeFrameLayout, new ResultsFragment())
                    .commit();

        });
        cardTimetable.setOnClickListener(v ->
        {
                Toast.makeText(getActivity(),
                        "Timetable Coming Soon",
                        Toast.LENGTH_SHORT).show();
        });
        homeClassestvViewAll.setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), ClassesActivity.class);
            Toast.makeText(getActivity(),
                    "More Classes Today",
                    Toast.LENGTH_SHORT).show();
            startActivity(i);
        });
        homeNoticestvViewAll.setOnClickListener(v -> {

          Intent i = new Intent(getActivity(), NoticesActivity.class);
          Toast.makeText(getActivity(),"More Notices",Toast.LENGTH_SHORT).show();
          startActivity(i);

        });
        homeContactstvViewAll.setOnClickListener(v -> {

            Intent i = new Intent(getActivity(), ContactUsActivity.class);
            Toast.makeText(getActivity(),"Faculty Contacts",Toast.LENGTH_SHORT).show();
            startActivity(i);

        });

        etSearch.setFocusable(false);
        etSearch.setClickable(true);

        etSearch.setOnClickListener(v -> showSearchOptions());

        return view;
    }


    private void showSearchOptions() {

        String[] options = {
                "📚 Courses",
                "📄 Notes",
                "📊 Results",
                "🗓 Timetable"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        builder.setTitle("Search");

        builder.setItems(options, (dialog, which) -> {

            BottomNavigationView bottomNav =
                    requireActivity().findViewById(R.id.homeBottomNav);

            switch (which) {

                case 0:
                    bottomNav.setSelectedItemId(R.id.bottomMenuCourses);
                    break;

                case 1:
                    bottomNav.setSelectedItemId(R.id.bottomMenuQRScanner);
                    break;

                case 2:
                    bottomNav.setSelectedItemId(R.id.bottomMenuResults);
                    break;

                case 3:
                    Toast.makeText(getActivity(),
                            "Timetable Coming Soon",
                            Toast.LENGTH_SHORT).show();
                    break;
            }

        });

        builder.show();
    }
}