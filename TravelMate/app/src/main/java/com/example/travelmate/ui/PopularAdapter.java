package com.example.travelmate.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;

import com.example.travelmate.R;
import com.example.travelmate.databinding.ViewholderPopularBinding;
import com.example.travelmate.model.PopularDomain;

import java.util.ArrayList;

public class PopularAdapter extends RecyclerView.Adapter<PopularAdapter.ViewHolder> {

    ArrayList<PopularDomain> items;
    Context context;

    public PopularAdapter(ArrayList<PopularDomain> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        ViewholderPopularBinding binding = ViewholderPopularBinding.inflate(
                LayoutInflater.from(context), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PopularDomain item = items.get(position);

        // 1. ដាក់ទិន្នន័យអក្សរ
        holder.binding.title.setText(item.getTitle());
        holder.binding.location.setText(item.getLocation());
        holder.binding.score.setText(String.valueOf(item.getScore()));

        if (holder.binding.price != null) {
            holder.binding.price.setText("$" + item.getPrice());
        }

        // 2. 👉 Logic រើសរូបភាពឱ្យត្រូវតាមឈ្មោះ (Smart Selection)
        int drawableId;
        String title = item.getTitle().toLowerCase(); // ប្ដូរទៅអក្សរតូចដើម្បីស្រួលឆែក

        if (title.contains("angkor")) {
            drawableId = R.drawable.angkor; // បើឈ្មោះមានពាក្យ Angkor -> ដាក់រូប Angkor
        } else if (title.contains("koh") || title.contains("beach")) {
            drawableId = R.drawable.koh_rong; // បើមានពាក្យ Koh ឬ Beach -> ដាក់រូប Koh Rong
        } else if (title.contains("kulen") || title.contains("mountain")) {
            drawableId = R.drawable.kulen; // បើមានពាក្យ Kulen -> ដាក់រូប Kulen
        } else if (title.contains("royal")) {
            drawableId = R.drawable.cat_city; // បើ Royal Palace -> ដាក់រូប City
        } else {
            drawableId = R.drawable.cat_nature; // ករណីផ្សេងៗ -> ដាក់រូប Nature
        }

        // 3. Load រូបភាព (ប្រើ drawableId ខាងលើ បើ URL ខូច)
        Glide.with(context)
                .load(item.getPic())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .placeholder(drawableId) // 👉 បង្ហាញរូបដែលរើសខាងលើ
                .error(drawableId)       // 👉 បង្ហាញរូបដែលរើសខាងលើ (បើ URL ខូច)
                .into(holder.binding.pic);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ViewholderPopularBinding binding;
        public ViewHolder(ViewholderPopularBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}