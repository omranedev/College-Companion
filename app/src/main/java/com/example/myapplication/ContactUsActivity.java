package com.example.myapplication;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class ContactUsActivity extends AppCompatActivity {

    EditText etEmail, etSubject, etMessage;
    EditText etMobile, etSms;
    Button btnEmail, btnSMS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        etEmail = findViewById(R.id.etEmail);
        etSubject = findViewById(R.id.etSubject);
        etMessage = findViewById(R.id.etMessage);

        etMobile = findViewById(R.id.etMobile);
        etSms = findViewById(R.id.etSms);

        btnEmail = findViewById(R.id.btnEmail);
        btnSMS = findViewById(R.id.btnSMS);



        if(ContextCompat.checkSelfPermission(ContactUsActivity.this,
                Manifest.permission.SEND_SMS)!= PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(ContactUsActivity.this,
                    new String[]{Manifest.permission.SEND_SMS},999);
        }

        btnSMS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    String strMobileno = etMobile.getText().toString();
                    String strMessage = etSms.getText().toString();


                    if (strMobileno.isEmpty() || strMessage.isEmpty()) {
                        Toast.makeText(ContactUsActivity.this,
                                "Please enter mobile number and message",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    SmsManager smsManager = SmsManager.getDefault();

                    smsManager.sendTextMessage(strMobileno,
                            null,strMessage,null,null);

                    Toast.makeText(ContactUsActivity.this, "SMS Send Successfully", Toast.LENGTH_SHORT).show();

                    etMobile.setText("");
                    etSms.setText("");
                }
                catch (Exception e)
                {
                    Toast.makeText(ContactUsActivity.this,
                            "Failed to send SMS",
                            Toast.LENGTH_SHORT).show();                }

            }


        });
        btnEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String strRecipent = etEmail.getText().toString();
                String strSubject = etSubject.getText().toString();
                String strBody = etMessage.getText().toString();

                if (strRecipent.isEmpty()
                        || strSubject.isEmpty()
                        || strBody.isEmpty()) {

                    Toast.makeText(ContactUsActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();

                    return;
                }
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822");  //only email app should be send

                intent.putExtra(Intent.EXTRA_EMAIL,new String[]{strRecipent});

                intent.putExtra(Intent.EXTRA_SUBJECT, strSubject);

                intent.putExtra(Intent.EXTRA_TEXT, strBody);

                try
                {
                    startActivity(Intent.createChooser(intent, "Choose Email App"));
                }
                catch (ActivityNotFoundException e)
                {
                    Toast.makeText(ContactUsActivity.this,
                            "No Email App Found",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}