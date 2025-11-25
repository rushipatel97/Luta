package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.dynamicLinkCustomScheme;
import static com.luta.trees.utils.Commons.getBadgeDescription;
import static com.luta.trees.utils.Commons.isRogersEnable;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.luta.trees.R;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.models.BadgeModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterBadges extends RecyclerView.Adapter<AdapterBadges.MyViewHolder> {

    private final Context context;
    private final ArrayList<BadgeModel> models;
    private boolean isAddMedia;
    public int otherUserId;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private RoundedImageView badgeImageView;
        private TextView badgeCountTextView;

        MyViewHolder(View view) {
            super(view);
            badgeImageView = view.findViewById(R.id.badgeImageView);
            badgeCountTextView = view.findViewById(R.id.badgeCountTextView);
        }
    }

    public AdapterBadges(Context context, ArrayList<BadgeModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_badges, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        BadgeModel model = models.get(position);

        Glide.with(context).load(model.badge_image).into(holder.badgeImageView);

        /*if (model.count == 0) {
            holder.badgeImageView.setImageTintList(ColorStateList.valueOf(Color.parseColor("#e2e2e2")));
            holder.badgeCountTextView.setVisibility(View.GONE);
        }else{
            holder.badgeImageView.setImageTintList(null);
            holder.badgeCountTextView.setVisibility(View.VISIBLE);
            holder.badgeCountTextView.setText(model.count + "");
        }*/

        holder.badgeCountTextView.setText(model.count + "");

        holder.badgeImageView.setOnClickListener(v -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == otherUserId) {
                showSingleBadgesDialog(model, false);
            } else {
                showSingleBadgesDialog(model, true);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }


    public void showSingleBadgesDialog(BadgeModel badgeModel, boolean hideShareButton) {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(context, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = ((Activity) context).getLayoutInflater().inflate(R.layout.popup_badges_detail, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView queTextView = bottomSheetView.findViewById(R.id.queTextView);
        AppCompatButton shareButton = bottomSheetView.findViewById(R.id.shareButton);
        TextView descriptionTextView = bottomSheetView.findViewById(R.id.descriptionTextView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                shareButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        queTextView.setText(badgeModel.badge_name);

        descriptionTextView.setText(getBadgeDescription(Integer.parseInt(badgeModel.badge_type), context));

        if (badgeModel.count == 0 || hideShareButton) {
            shareButton.setVisibility(View.GONE);
        }
        shareButton.setOnClickListener(v -> shareBagde(badgeModel));

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private void shareBagde(BadgeModel badgeModel) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ProgressDialog progressDialog = ProgressDialog.show(context);
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://www.rogers.com/app/inviteUser?uid=" + userId))
                .setDomainUriPrefix(context.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setDescription(badgeModel.badge_name)
                                .setImageUrl(Uri.parse(badgeModel.badge_image))
                                .build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(context.getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(context.getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(context.getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(context.getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(context.getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(context.getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(context.getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {
                        String message = context.getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges);
                        if (isRogersEnable()) {
                            message = context.getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges_rogers);
                        }
                        BadgeModel badgeModels = new BadgeModel(0, userId, context.getResources().getString(R.string.str_social_butterfly), context.getResources().getString(R.string.socialbutterfly), "3");
                        ((OtherUserProfileScreen) context).postUserBadges(context, badgeModels, "badgeModel");

                        String shortLink = task.getResult().getShortLink().toString();

                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, context.getResources().getString(R.string.str_i_earned_a) + badgeModel.badge_name + message + shortLink);
                        context.startActivity(Intent.createChooser(shareIntent, context.getResources().getString(R.string.invite)));
                    }
                });
    }
}