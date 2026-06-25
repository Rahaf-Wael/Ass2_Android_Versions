package com.example.ass2_androidversions;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ass2_androidversions.databinding.ItemVersionBinding;
import java.util.ArrayList;

public class AndroidAdapter extends RecyclerView.Adapter<AndroidAdapter.AndroidVersionViewHolder> {

    private ArrayList<AndroidVersion> androidVersionsList;
    private Context context;

    public AndroidAdapter(Context context, ArrayList<AndroidVersion> androidVersionsList) {
        this.context = context;
        this.androidVersionsList = androidVersionsList;
    }

    @NonNull
    @Override
    public AndroidVersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemVersionBinding binding = ItemVersionBinding.inflate(LayoutInflater.from(context), parent, false);
        return new AndroidVersionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AndroidVersionViewHolder holder, int position) {
        AndroidVersion currentAndroidVersion = androidVersionsList.get(position);

        holder.binding.ImageViewLogo.setImageResource(currentAndroidVersion.getImageResId());
        holder.binding.TextViewVersioName.setText(currentAndroidVersion.getCodeName());
        holder.binding.TextViewVersioNumber.setText(currentAndroidVersion.getVersion());

        // تطبيق الألوان المتناوبة (الزوجي أبيض، الفردي رمادي أغمق قليلاً للتباين)
        if (position % 2 == 0) {
            holder.binding.cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
        } else {
            holder.binding.cardView.setCardBackgroundColor(Color.parseColor("#E0E0E0"));
        }

        // التعامل مع الضغط
        holder.binding.getRoot().setOnClickListener(v -> {
            String message = "You selected: " + currentAndroidVersion.getCodeName() + " (" + currentAndroidVersion.getVersion() + ")";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return androidVersionsList.size();
    }

    public static class AndroidVersionViewHolder extends RecyclerView.ViewHolder {
        ItemVersionBinding binding;

        public AndroidVersionViewHolder(ItemVersionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}