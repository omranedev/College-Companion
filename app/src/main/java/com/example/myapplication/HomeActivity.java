package com.example.myapplication;

import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.Fragment.CoursesFragment;
import com.example.myapplication.Fragment.EntertainmentFragment;
import com.example.myapplication.Fragment.HomeFragment;
import com.example.myapplication.Fragment.QRScannerFragment;
import com.example.myapplication.Fragment.ResultsFragment;
import com.example.myapplication.GoogleMap.MyLocationActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener
{
 boolean doubleTap = false;
 SharedPreferences preferences;
 SharedPreferences.Editor editor;

 FrameLayout HomeframeLayout;
 BottomNavigationView bottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();
        boolean isFirstTime = preferences.getBoolean("isFirstTime",true);
        if(isFirstTime)
        {
            welcome();
        }
        HomeframeLayout = findViewById(R.id.homeFrameLayout);
        bottomNavigationView = findViewById(R.id.homeBottomNav);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.bottomMenuHome);
    }
    private void welcome()
    {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("College Companion App");
        ad.setMessage("Welcome to College Companion App");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).show();
        editor.putBoolean("isFirstTime",false).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.home_menu,menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if(item.getItemId()==R.id.menuHomeMyProfile)
        {
            Toast.makeText(this,"My Profile click", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,MyProfileActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeMyLocation)
        {
            Toast.makeText(this,"My Location click", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this, MyLocationActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeSettings)
        {
            Toast.makeText(this,"Setting click", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,MySettingsActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeContactUs)
        {
            Toast.makeText(this,"Contact Us click", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,ContactUsActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeAboutUs)
        {
            Toast.makeText(this,"AboutUs click", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,AboutUsActivity.class);
            startActivity(i);
        }
        else if(item.getItemId()==R.id.menuHomeLogout)
        {
              logout();
        }
        return true;
    }

    private void logout()
    {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Logout");
        ad.setMessage("Are you sure you want to Logout");
        ad.setPositiveButton("Cancel", (dialog, which) -> dialog.cancel());
        ad.setNegativeButton("Logout", (dialog, which) -> {
            LoginActivity.logout(HomeActivity.this);
        }).show();
    }

    CoursesFragment coursesFragment = new CoursesFragment();
    HomeFragment homeFragment = new HomeFragment();
    ResultsFragment resultsFragment = new ResultsFragment();
    QRScannerFragment qrScannerFragment = new QRScannerFragment();
    EntertainmentFragment entertainmentFragment = new EntertainmentFragment();
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item)
    {
        if (item.getItemId() == R.id.bottomMenuHome)
        {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.homeFrameLayout, homeFragment)
                    .commit();
        }
        else if (item.getItemId() == R.id.bottomMenuCourses)
        {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.homeFrameLayout, coursesFragment)
                    .commit();
        }
        else if (item.getItemId() == R.id.bottomMenuQRScanner) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.homeFrameLayout, qrScannerFragment)
                    .commit();
            Intent intent = new Intent(HomeActivity.this, QRCodeScannerActivity.class);
            startActivity(intent);
        }
        else if (item.getItemId() == R.id.bottomMenuResults)
        {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.homeFrameLayout, resultsFragment)
                    .commit();
        }
        else if (item.getItemId() == R.id.bottomMenuEntertainment)
        {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.homeFrameLayout, entertainmentFragment)
                    .commit();
        }

        return true;
    }

    @Override
    public void onBackPressed()
    {
        if (doubleTap)
        {
            finishAffinity();
        } else
        {
            Toast.makeText(HomeActivity.this, "Double tap to exit app", Toast.LENGTH_SHORT).show();
            doubleTap = true;
            Handler h = new Handler();
            h.postDelayed(new Runnable() {
                @Override
                public void run()
                {
                    doubleTap = false;
                }
            },2000);
        }
    }
}