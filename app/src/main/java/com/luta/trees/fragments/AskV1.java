package com.luta.trees.fragments;

import static com.luta.trees.utils.Commons.getQuestionsLoadApi;
import static com.luta.trees.utils.Commons.isLutaDemoEnable;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.luta.trees.R;
import com.luta.trees.activities.AskQuestionScreenV2;
import com.luta.trees.activities.ContestsScreen;
import com.luta.trees.activities.HomeScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.adapters.AdapterFeedQAndA;
import com.luta.trees.adapters.AdapterMainFeedQAndA;
import com.luta.trees.models.MainFeedModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.TrendingHashTagModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class AskV1 extends Fragment {

    private View view;
    private RecyclerView recyclerView;
    private NestedScrollView scrollView;
    private UserModel userModel;
    public ArrayList<QuestionModel> questionModels = new ArrayList<>();
    public ArrayList<MainFeedModel> mainFeedModels = new ArrayList<>();
    private ArrayList<TrendingHashTagModel> trendingHashTagModels = new ArrayList<>();
    private ChipGroup chipGroup;
    private View viewLine;
    private TextView trendingTextView;

    public int pageNumber = 1;
    private LinearLayoutManager mLayoutManager;
    public int pastVisiblesItems, visibleItemCount, totalItemCount = 0;
    public boolean loading = true;
    public int totalitems = 0;
    private AdapterFeedQAndA adapterAskLutaCommunity;
    private AdapterMainFeedQAndA adapterMainFeedQAndA;
    private RelativeLayout rel22;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.activity_questions_v1, container, false);

        setids();
        return view;
    }

    private void setids() {
        recyclerView = view.findViewById(R.id.recyclerView);
        TextView askButton = view.findViewById(R.id.askButton);
        chipGroup = view.findViewById(R.id.chipGroup);
        rel22 = view.findViewById(R.id.rel22);
        scrollView = view.findViewById(R.id.scrollView);
        viewLine = view.findViewById(R.id.viewLine);
        trendingTextView = view.findViewById(R.id.trendingTextView);
        TextView currentCampaignTextView = view.findViewById(R.id.currentCampaignTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(requireActivity());
                rel22.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                askButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                currentCampaignTextView.setTextColor(backgroundColor);
            }
        }
        rel22.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ContestsScreen.class);
            startActivity(intent);
        });
        if (Commons.isRogersEnable() ) {
            adapterMainFeedQAndA = new AdapterMainFeedQAndA(getActivity(), mainFeedModels, true);
            mLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            recyclerView.setLayoutManager(mLayoutManager);
            recyclerView.setAdapter(adapterMainFeedQAndA);

        } else {
            adapterAskLutaCommunity = new AdapterFeedQAndA(getActivity(), questionModels, true);
            mLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            recyclerView.setLayoutManager(mLayoutManager);
            recyclerView.setAdapter(adapterAskLutaCommunity);
        }
        scrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
            @Override
            public void onScrollChanged() {
                View view = (View) scrollView.getChildAt(scrollView.getChildCount() - 1);

                int diff = (view.getBottom() - (scrollView.getHeight() + scrollView
                        .getScrollY()));

                if (diff == 0) {
                    visibleItemCount = mLayoutManager.getChildCount();
                    totalItemCount = mLayoutManager.getItemCount();
                    pastVisiblesItems = mLayoutManager.findFirstVisibleItemPosition();

                    loading = totalitems < totalItemCount;
                    if (loading) {
                        if ((visibleItemCount + pastVisiblesItems) >= totalItemCount) {
                            totalitems = totalItemCount;
                            loading = false;
                            pageNumber = pageNumber + 1;
                            if (Commons.isRogersEnable() ) {
                                ((HomeScreen) getActivity()).getMainFeed(getActivity(), pageNumber, getQuestionsLoadApi);
                            } else {
                                ((HomeScreen) getActivity()).getQuestionV1(getActivity(), pageNumber, getQuestionsLoadApi);
                            }


                        }
                    }
                }
            }
        });

       /* recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                if (dy > 0) {
                    visibleItemCount = mLayoutManager.getChildCount();
                    totalItemCount = mLayoutManager.getItemCount();
                    pastVisiblesItems = mLayoutManager.findFirstVisibleItemPosition();

                    loading = totalitems < totalItemCount;
                    if (loading) {
                        if ((visibleItemCount + pastVisiblesItems) >= totalItemCount) {
                            totalitems = totalItemCount;
                            loading = false;
                            pageNumber = pageNumber + 1;
                            if (Commons.isRogersEnable()) {
                                ((RBCHomeScreen) getActivity()).getMainFeed(getActivity(), pageNumber, getQuestionsLoadApi);
                            } else {
                                ((RBCHomeScreen) getActivity()).getQuestionV1(getActivity(), pageNumber, getQuestionsLoadApi);
                            }


                        }
                    }
                }
            }
        });*/

        askButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(getActivity(), getString(R.string.login_first_t), false);
                return;
            }

            Intent intent = new Intent(getActivity(), AskQuestionScreenV2.class);
            intent.putExtra("userModel", userModel);
            requireActivity().startActivityForResult(intent, 112);
        });
    }

    public void setAdapter(ArrayList<QuestionModel> questionModels, UserModel userModel) {
        this.userModel = userModel;

        if (questionModels.size() > 0) {
            questionModels.add(1, new QuestionModel());
        } else {
            questionModels.add(new QuestionModel());
        }
        this.questionModels.addAll(questionModels);
        adapterAskLutaCommunity.notifyDataSetChanged();

        ((HomeScreen) requireActivity()).usersuggestion(getActivity(), 1, "usersuggestion");
    }

    public void setMainFeedAdapter(ArrayList<MainFeedModel> mainFeedModels, UserModel userModel) {
        this.userModel = userModel;

        if (mainFeedModels.size() > 0) {
            mainFeedModels.add(1, new MainFeedModel());
        } else {
            mainFeedModels.add(new MainFeedModel());
        }
        this.mainFeedModels.addAll(mainFeedModels);
        adapterMainFeedQAndA.notifyDataSetChanged();

        ((HomeScreen) requireActivity()).usersuggestion(getActivity(), 1, "usersuggestion");
    }

    public void setQuizContest(int count) {
        if (count > 0) {
            if (!Commons.isRogersEnable()) {
                rel22.setVisibility(View.VISIBLE);
            }

        } else {
            rel22.setVisibility(View.GONE);
        }
    }

    public void setAdapterLoad(ArrayList<QuestionModel> questionModels, UserModel userModel) {
        this.questionModels.addAll(questionModels);
        adapterAskLutaCommunity.notifyDataSetChanged();
    }

    public void setMainFeedAdapterLoad(ArrayList<MainFeedModel> mainFeedModels, UserModel userModel) {
        this.mainFeedModels.addAll(mainFeedModels);
        adapterMainFeedQAndA.notifyDataSetChanged();
    }

    public void setConnections(ArrayList<UserModel> connectionsList) {
        if (Commons.isRogersEnable() ) {
            adapterMainFeedQAndA.connectionsList = connectionsList;

            if (adapterMainFeedQAndA.adapterConnections != null) {
                adapterMainFeedQAndA.adapterConnections.notifyDataSetChanged();
            }
            adapterMainFeedQAndA.notifyDataSetChanged();
        } else {
            adapterAskLutaCommunity.connectionsList = connectionsList;

            if (adapterAskLutaCommunity.adapterConnections != null) {
                adapterAskLutaCommunity.adapterConnections.notifyDataSetChanged();
            }
            adapterAskLutaCommunity.notifyDataSetChanged();
        }

    }

    public void setConnectionsLoad(ArrayList<UserModel> connectionsList) {
        if (Commons.isRogersEnable() ) {
            adapterMainFeedQAndA.connectionsList.addAll(connectionsList);
            if (adapterMainFeedQAndA.adapterConnections != null) {
                adapterMainFeedQAndA.adapterConnections.notifyItemRangeChanged(adapterMainFeedQAndA.connectionsList.size() - connectionsList.size(),
                        adapterMainFeedQAndA.connectionsList.size());
            }
        } else {
            adapterAskLutaCommunity.connectionsList.addAll(connectionsList);
            if (adapterAskLutaCommunity.adapterConnections != null) {
                adapterAskLutaCommunity.adapterConnections.notifyItemRangeChanged(adapterAskLutaCommunity.connectionsList.size() - connectionsList.size(),
                        adapterAskLutaCommunity.connectionsList.size());
            }
        }

    }

    public void setTrending(ArrayList<TrendingHashTagModel> trendingHashTagModels) {
        this.trendingHashTagModels = trendingHashTagModels;

        Typeface typeface = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            typeface = requireActivity().getResources().getFont(R.font.poppins_medium);
        }

        chipGroup.removeAllViews();
        chipGroup.removeAllViewsInLayout();

        if (trendingHashTagModels.size() == 0) {
            chipGroup.setVisibility(View.GONE);
            trendingTextView.setVisibility(View.GONE);
            viewLine.setVisibility(View.GONE);
        } else {
            chipGroup.setVisibility(View.VISIBLE);
            trendingTextView.setVisibility(View.VISIBLE);
            viewLine.setVisibility(View.VISIBLE);
        }

        for (int i = 0; i < trendingHashTagModels.size(); i++) {
            TextView textView = new TextView(getActivity());
            textView.setText(trendingHashTagModels.get(i).hashtag);
            textView.setBackground(getActivity().getDrawable(R.drawable.chip_background));
            textView.setPadding(15, 10, 15, 10);
            textView.setTextSize(13);
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
            textView.setTextColor(getResources().getColor(R.color.appColor));

            textView.setOnClickListener(view -> {
                Intent intent = new Intent(getActivity(), TrendingHashTagQuestions.class);
                intent.putExtra("hashtag", textView.getText().toString().trim());
                startActivity(intent);
            });
            chipGroup.addView(textView);
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        if (Commons.isLikeUpdated || Commons.isCommentUpdated) {
            if (Commons.isRogersEnable() ) {
                if (adapterMainFeedQAndA != null && mainFeedModels != null) {
                    for (int i = 0; i < mainFeedModels.size(); i++) {
                        if (mainFeedModels.get(i).questioninfo.id == Commons.postId) {
                            if (Commons.isLikeUpdated) {
                                mainFeedModels.get(i).questioninfo.likeCount = Commons.likeCount;
                                mainFeedModels.get(i).questioninfo.isLikeByYou = Commons.isLiked;
                                adapterMainFeedQAndA.notifyItemChanged(i);
                            }
                            if (Commons.isCommentUpdated) {
                                mainFeedModels.get(i).questioninfo.replyCount = Commons.commentCount;
                                adapterMainFeedQAndA.notifyItemChanged(i);
                            }
                            break;

                        } else if ((mainFeedModels.get(i).challengeinfo.id == Commons.postId)) {
                            if (Commons.isLikeUpdated) {
                                mainFeedModels.get(i).challengeinfo.likeCount = Commons.likeCount;
                                mainFeedModels.get(i).challengeinfo.isLikeByYou = Commons.isLiked;
                                adapterMainFeedQAndA.notifyItemChanged(i);
                            }
                            if (Commons.isCommentUpdated) {
                                mainFeedModels.get(i).challengeinfo.commentCount = Commons.commentCount;
                                adapterMainFeedQAndA.notifyItemChanged(i);
                            }
                            break;
                        }
                    }

                    Commons.likeCount = 0;
                    Commons.commentCount = 0;
                    Commons.postId = 0;
                    Commons.isLikeUpdated = false;
                    Commons.isCommentUpdated = false;
                    Commons.isLiked = 0;
                }
            } else {
                if (adapterAskLutaCommunity != null && questionModels != null) {
                    for (int i = 0; i < questionModels.size(); i++) {
                        if (questionModels.get(i).id == Commons.postId) {
                            if (Commons.isLikeUpdated) {
                                questionModels.get(i).likeCount = Commons.likeCount;
                                questionModels.get(i).isLikeByYou = Commons.isLiked;
                                adapterAskLutaCommunity.notifyItemChanged(i);
                            }
                            if (Commons.isCommentUpdated) {
                                questionModels.get(i).replyCount = Commons.commentCount;
                                adapterAskLutaCommunity.notifyItemChanged(i);
                            }
                            break;

                        }
                    }

                    Commons.likeCount = 0;
                    Commons.commentCount = 0;
                    Commons.postId = 0;
                    Commons.isLikeUpdated = false;
                    Commons.isCommentUpdated = false;
                    Commons.isLiked = 0;
                }
            }

        }
    }
}
