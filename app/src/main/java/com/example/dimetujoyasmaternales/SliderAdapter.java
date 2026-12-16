package com.example.dimetujoyasmaternales;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.SliderViewHolder> {

    private final List<Integer> imagenesDrawable;

    public SliderAdapter(List<Integer> imagenesDrawable) {
        this.imagenesDrawable = imagenesDrawable;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.slide_item_container, parent, false);
        return new SliderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
        int resIdImagen = imagenesDrawable.get(position);
        holder.ivSlideImagen.setImageResource(resIdImagen);
    }

    @Override
    public int getItemCount() {
        return imagenesDrawable.size();
    }

    static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView ivSlideImagen;

        SliderViewHolder(@NonNull View itemView) {
            super(itemView);
            ivSlideImagen = itemView.findViewById(R.id.ivSlideImagen);
        }
    }
}