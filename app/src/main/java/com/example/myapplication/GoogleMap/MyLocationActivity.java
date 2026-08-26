package com.example.myapplication.GoogleMap;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import com.example.myapplication.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.myapplication.databinding.ActivityMyLocationBinding;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

public class MyLocationActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMyLocationBinding binding;

    LocationManager locationManager;
    public final int REQUEST_LOCATION_SERVICE_CODE = 999;

    //location store latitude,longitude,address,altitude;

    double latitude, longitude;
    String address;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);


        binding = ActivityMyLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        BottomNavigationView bottomNav;
        bottomNav = findViewById(R.id.bottomNav);

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_normal) {
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
            } else if (item.getItemId() == R.id.nav_satellite) {
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            } else if (item.getItemId() == R.id.nav_terrain) {
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
            } else if (item.getItemId() == R.id.nav_hybrid) {
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
            } else if (item.getItemId() == R.id.nav_none) {
                mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
            }

            return true;
        });

        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        //Check the permission granted or not
        //ActivityCompact check or request the permission

        if (ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(MyLocationActivity.this,
                    new String[]
                            {Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_LOCATION_SERVICE_CODE);
        }
        else if (ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(MyLocationActivity.this,
                    new String[]
                            {Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_LOCATION_SERVICE_CODE);
        }


        if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                    10000,
                    10,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            //GeoCoder = convert latitude and longitude =into address and vice versa

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);
                            try {
                                List<Address> addressList = geocoder.getFromLocation(latitude, longitude, 1);
                                address = addressList.get(0).getAddressLine(0) +
                                        ",  " + addressList.get(0).getLocality() + addressList.get(0).getCountryName();


                                LatLng myCurrentLocation = new LatLng(latitude, longitude);
                                mMap.clear();
                                mMap.addMarker(new MarkerOptions()
                                        .position(myCurrentLocation)
                                        .title(address)
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCurrentLocation, 16), 5000, null);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        } else if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,
                    10000,
                    10,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);
                            try {

                                List<Address> addressList = geocoder.getFromLocation(latitude, longitude, 1);
                                address = addressList.get(0).getAddressLine(0) +
                                        ",  " + addressList.get(0).getLocality() + addressList.get(0).getCountryName();


                                LatLng myCurrentLocation = new LatLng(latitude, longitude);
                                mMap.clear();
                                mMap.addMarker(new MarkerOptions()
                                        .position(myCurrentLocation)
                                        .title(address)
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCurrentLocation, 16), 5000, null);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        if (ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED ||
                ActivityCompat.checkSelfPermission(MyLocationActivity.this,
                        Manifest.permission.ACCESS_COARSE_LOCATION)
                        == PackageManager.PERMISSION_GRANTED) {

            mMap.setMyLocationEnabled(true);
        }
//        LatLng gpg = new LatLng(21.436355536842864, 80.19932288175669);
//
//        mMap.addMarker(new MarkerOptions()
//                .position(gpg)
//                .title("Government Polytechnic Gondia"));;
//        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(gpg,16),8000,null);
//        mMap.addCircle(new CircleOptions()
//                .center(gpg)
//                .radius(100)
//                .strokeColor(Color.parseColor("#0000FF"))
//                .fillColor(Color.parseColor("#440000FF")));
//        LatLng p1 = new LatLng(21.4368, 80.1988);
//        LatLng p2 = new LatLng(21.4368, 80.1998);
//        LatLng p3 = new LatLng(21.4359, 80.1998);
//        LatLng p4 = new LatLng(21.4359, 80.1988);
//        mMap.addPolyline(new PolylineOptions()
//                .add(p1, p2, p3, p4, p1)
//                .color(Color.RED)
//                .width(5));
    }
}
