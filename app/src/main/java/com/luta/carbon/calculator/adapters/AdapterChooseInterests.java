package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.models.UserCategoryInfoModel;

import java.util.ArrayList;

public class AdapterChooseInterests extends RecyclerView.Adapter<AdapterChooseInterests.MyViewHolder> {

    private Context context;
    public ArrayList<UserCategoryInfoModel> models;
    public ArrayList<Integer> integers = new ArrayList<>();

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private ImageView imageView;
        private TextView textView;
        private RelativeLayout mainRelative;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            textView = view.findViewById(R.id.textView);
            mainRelative = view.findViewById(R.id.mainRelative);
        }
    }

    public AdapterChooseInterests(Context context, ArrayList<UserCategoryInfoModel> models,
                                  ArrayList<Integer> integers) {
        this.context = context;
        this.models = models;
        this.integers = integers;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_choose_interests, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        UserCategoryInfoModel model = models.get(position);

        holder.textView.setText(model.category);

        holder.itemView.setOnClickListener(view -> {
            SendIds sendIds = (SendIds) context;
            sendIds.sendid(model.id);
        });

        setClicks(holder.mainRelative, integers.contains(model.id), holder.imageView, holder.textView);
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public interface SendIds {
        void sendid(int id);
    }

    private void setClicks(RelativeLayout relativeLayout, boolean isSelected,
                           ImageView imageView, TextView textView) {
        if (isSelected) {
            imageView.setImageResource(R.drawable.check);
            relativeLayout.setBackground(context.getDrawable(R.drawable.selected_button));
            textView.setTextColor(context.getResources().getColor(R.color.white));
        } else {
            imageView.setImageResource(R.drawable.add_circle);
            relativeLayout.setBackground(context.getDrawable(R.drawable.unselected_button_interests));
            textView.setTextColor(context.getResources().getColor(R.color.black));
        }
    }
}

