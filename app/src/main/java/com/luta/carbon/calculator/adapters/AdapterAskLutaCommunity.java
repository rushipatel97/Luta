package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.AnswersScreen;
import com.luta.carbon.calculator.activities.RBCHomeScreen;
import com.luta.carbon.calculator.activities.SearchQuestionScreen;
import com.luta.carbon.calculator.models.QuestionModel;

import java.util.ArrayList;

public class AdapterAskLutaCommunity extends RecyclerView.Adapter<AdapterAskLutaCommunity.MyViewHolder> {

    private Context context;
    private ArrayList<QuestionModel> questionModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView textView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterAskLutaCommunity(Context context, ArrayList<QuestionModel> questionModels) {
        this.context = context;
        this.questionModels = questionModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_ask_que, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        QuestionModel questionModel = questionModels.get(position);
        holder.textView.setText(questionModel.title);

        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, AnswersScreen.class);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("questionId", questionModel.id);
            if (context instanceof RBCHomeScreen) {
                ((RBCHomeScreen) context).startActivityForResult(intent, 112);
            } else {
                ((SearchQuestionScreen) context).startActivityForResult(intent, 112);
            }
        });
    }

    @Override
    public int getItemCount() {
        return questionModels.size();
    }
}

