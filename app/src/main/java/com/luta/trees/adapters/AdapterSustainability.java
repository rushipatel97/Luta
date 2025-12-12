package com.luta.trees.adapters;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.luta.trees.R;
import com.luta.trees.activities.AddUserInfoScreen;
import com.luta.trees.activities.RedeemGHGCoins;
import com.luta.trees.models.SustainabilityLocalModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AdapterSustainability extends RecyclerView.Adapter<AdapterSustainability.MyViewHolder> {

    private final Context context;
    private final ArrayList<SustainabilityLocalModel> sustainabilityLocalModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView furnaceTextView;
        private ImageView imageView;
        private ImageView infoImageView;

        MyViewHolder(View view) {
            super(view);

            furnaceTextView = view.findViewById(R.id.furnaceTextView);
            imageView = view.findViewById(R.id.imageView);
            infoImageView = view.findViewById(R.id.infoImageView);
        }
    }

    public AdapterSustainability(Context context, ArrayList<SustainabilityLocalModel> sustainabilityLocalModels) {
        this.context = context;
        this.sustainabilityLocalModels = sustainabilityLocalModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_impact_recommendations, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.furnaceTextView.setText(sustainabilityLocalModels.get(position).message);

        if (sustainabilityLocalModels.get(position).isAction) {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.rightarr));
        } else {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.profile_following_check));
        }

        if (!sustainabilityLocalModels.get(position).isAction && sustainabilityLocalModels.get(position).type == 1) {
            holder.infoImageView.setVisibility(View.VISIBLE);
        } else {
            holder.infoImageView.setVisibility(View.GONE);
        }

        if (sustainabilityLocalModels.get(position).actionImage) {
            holder.imageView.setVisibility(View.VISIBLE);
        } else {
            holder.imageView.setVisibility(View.GONE);
        }

        holder.infoImageView.setOnClickListener(view -> showNetDialogForPopUp());

        holder.imageView.setOnClickListener(view -> {
            if (sustainabilityLocalModels.get(position).isAction) {
                if (sustainabilityLocalModels.get(position).type == 1) {
                    showAlert(true, context.getResources().getString(R.string.str_are_you_sure_you_want_to_upgrade_heating));
                } else if (sustainabilityLocalModels.get(position).type == 2) {
                    showAlert(false, context.getResources().getString(R.string.str_are_you_sure_you_want_to_upgrade_cooling));
                } else if (sustainabilityLocalModels.get(position).type == 3) {


                    if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
                        Intent intent = new Intent(context, RedeemGHGCoins.class);
                        intent.putExtra("isFromEcoChampion", true);
                        intent.putExtra("isFromPlantTrees", true);
                        context.startActivity(intent);
                    } else {
                        int plantTrees = 0;
                        Pattern pattern = Pattern.compile("\\b\\d+\\b"); // Matches one or more digits
                        Matcher matcher = pattern.matcher(sustainabilityLocalModels.get(position).message);

                        while (matcher.find()) {
                            plantTrees = Integer.parseInt(matcher.group());
                            System.out.println("Digit found: " + matcher.group());
                        }
                        showEnterQtyDialog(plantTrees);
                    }

                }
            }
        });

        holder.furnaceTextView.setOnClickListener(view -> {
            if (sustainabilityLocalModels.get(position).isAction) {
                if (sustainabilityLocalModels.get(position).type == 4) {
                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    Uri uri = Uri.fromParts("package", context.getPackageName(), null);
                    intent.setData(uri);
                    context.startActivity(intent);
                }
            }
        });
    }

    private void showEnterQtyDialog(int plantTrees) {
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_enter_qty_buy_now);
        ImageView closeImageView = dialog.findViewById(R.id.closeImageView);
        EditText enterQtyEditText = dialog.findViewById(R.id.enterQtyEditText);
        RelativeLayout linearLayout4 = dialog.findViewById(R.id.linearLayout4);
        RelativeLayout linearLayout1 = dialog.findViewById(R.id.linearLayout1);
        RelativeLayout linearLayout2 = dialog.findViewById(R.id.linearLayout2);
        View view2 = dialog.findViewById(R.id.view2);
        AppCompatButton nextQtyBtn = dialog.findViewById(R.id.nextQtyBtn);
        linearLayout4.setVisibility(View.GONE);
        linearLayout1.setVisibility(View.GONE);
        linearLayout2.setVisibility(View.GONE);
        enterQtyEditText.setText("" + plantTrees);
        view2.setVisibility(View.GONE);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                nextQtyBtn.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        closeImageView.setOnClickListener(view1 -> {
            Commons.hideKeyboard((Activity) context);
            dialog.dismiss();
        });
        nextQtyBtn.setOnClickListener(view1 -> {
            String no_of_trees = enterQtyEditText.getText().toString();
            if (!no_of_trees.isEmpty() && Integer.parseInt(no_of_trees) > 0) {
                Commons.hideKeyboard((Activity) context);
                dialog.dismiss();
                Intent intent = new Intent(context, AddUserInfoScreen.class);
                intent.putExtra("isFromCarbonNeutral", true);
                intent.putExtra("isFromMyAction", true);
                intent.putExtra("quantity", 1);
                intent.putExtra("number_of_trees", no_of_trees);
                intent.putExtra("amount", 5.0 * Integer.parseInt(no_of_trees));
                intent.putExtra("originalAmount", 5.0);
                ((Activity) context).startActivityForResult(intent, 121);
            } else {
                Toast.makeText(context, context.getResources().getString(R.string.str_please_enter_quantity), Toast.LENGTH_SHORT).show();
            }

        });
        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    @Override
    public int getItemCount() {
        return sustainabilityLocalModels.size();
    }

    private void showAlert(boolean position, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton(context.getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    UpgradeImpact upgradeImpact = (UpgradeImpact) context;
                    upgradeImpact.upgrade(position ? 0 : 1);
                })
                .setNegativeButton(context.getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    public interface UpgradeImpact {
        void upgrade(int pos);
    }

    public void showNetDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(context, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = ((Activity) context).getLayoutInflater().inflate(R.layout.dialog_furnace_info, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }
}