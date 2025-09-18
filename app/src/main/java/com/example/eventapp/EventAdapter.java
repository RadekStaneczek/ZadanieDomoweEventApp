package com.example.eventapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EventAdapter extends RecyclerView.Adapter<Holder> {

    Context context;
    ArrayList<Event> events;

    public EventAdapter(Context context, ArrayList<Event> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(context).inflate(R.layout.event_template,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Event event = events.get(position);
        holder.Title.setText(event.getTitle());
        holder.shortDesc.setText(event.getDate() + "\n" + event.getShortDesc());
        holder.image.setImageResource(event.getImageResId());
        holder.more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, MainActivity2.class);
                intent.putExtra("location", event.getLocation());
                intent.putExtra("longDesc", event.getLongDesc());
                intent.putExtra("img", event.getImageResId());
                try{
                    context.startActivity(intent);
                }catch (Exception e)
                {

                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return events.size();
    }
}
