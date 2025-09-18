package com.example.eventapp;

import android.content.res.TypedArray;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {
    ArrayList<Event> events;
    String[] titles;
    String[] dates;
    String[] shortDescs;
    String[] longDescs;
    String[] locations;
    TypedArray images;
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView = findViewById(R.id.recyclerView);

        events = new ArrayList<>();

        titles = getResources().getStringArray(R.array.event_titles);
        dates = getResources().getStringArray(R.array.event_dates);
        shortDescs = getResources().getStringArray(R.array.event_short_descs);
        longDescs = getResources().getStringArray(R.array.event_long_descs);
        locations = getResources().getStringArray(R.array.event_locations);
        images = getResources().obtainTypedArray(R.array.event_images);
        for(int i=0;i<titles.length;i++)
        {
            int imageResId = images.getResourceId(i, 0);
            events.add(new Event(titles[i],dates[i],shortDescs[i],longDescs[i],locations[i],imageResId));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new EventAdapter(this,events));


    }
}