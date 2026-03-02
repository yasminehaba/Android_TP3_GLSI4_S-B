package com.example.tp3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
EditText edURL, edLocation, edText;
Button btnUrl, btnLocation , btnText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edURL= findViewById(R.id.editTextText);
        edLocation= findViewById(R.id.editTextText2);
        edText= findViewById(R.id.editTextText3);

        btnUrl= findViewById(R.id.button);
        btnLocation= findViewById(R.id.button2);
        btnText= findViewById(R.id.button3);

        btnUrl.setOnClickListener(this);
        btnLocation.setOnClickListener(this);
        btnText.setOnClickListener(this);


    }

    public void onClick(View view){
        Intent i = new Intent();
        if(view.getId() == R.id.button){
            String url=edURL.getText().toString().trim();
            if(url.isEmpty()){
                Toast.makeText(this,"URL invalid", Toast.LENGTH_SHORT).show();
                return;
            }
            else{
                i= new Intent(Intent.ACTION_VIEW);
                if(!url.startsWith("http://") && !url.startsWith("https://")){
                    url="http://" +url;
                }
                i.setData(Uri.parse(url));
            }
        }
        else if(view.getId()== R.id.button2){
            String location = edLocation.getText().toString().trim();
            if(location.isEmpty()){
                Toast.makeText(this,"Enter a location",Toast.LENGTH_SHORT).show();
                return;
            }
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            i=new Intent(Intent.ACTION_VIEW, uri);
            i.setPackage("com.google.android.apps.maps");
        }
        else{
            String txt=edText.getText().toString().trim();
            if(txt.isEmpty()){
                Toast.makeText(this,"Enter a text ",Toast.LENGTH_SHORT).show();
                return;
            }
            i=new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT,txt);
        }
        startActivity(i);
    }
}