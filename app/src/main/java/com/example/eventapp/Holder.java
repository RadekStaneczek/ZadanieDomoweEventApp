package com.example.eventapp;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class Holder extends RecyclerView.ViewHolder{
    TextView Title;
    TextView shortDesc;
    Button more;
    ImageView image;
    public Holder(@NonNull View itemView) {
        super(itemView);
        Title = itemView.findViewById(R.id.tytul);
        shortDesc = itemView.findViewById(R.id.dataOpis);
        more = itemView.findViewById(R.id.button);
        image = itemView.findViewById(R.id.imageView);
        more.setText(itemView.getResources().getText(R.string.button));
    }


}
