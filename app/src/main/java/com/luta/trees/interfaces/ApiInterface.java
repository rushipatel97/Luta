package com.luta.trees.interfaces;

import com.google.gson.JsonElement;
import com.luta.trees.models.AddChallengesModel;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.AverageEngagementModel;
import com.luta.trees.models.BadgeModel;
import com.luta.trees.models.BlockUserModel;
import com.luta.trees.models.ConnectWithHydroModel;
import com.luta.trees.models.DailyEngagementModel;
import com.luta.trees.models.DeviceTokenModel;
import com.luta.trees.models.ElectrificationJourneyAnswerModel;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.InHomeConsultationModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.ListCommentModel;
import com.luta.trees.models.MuteNotificationModel;
import com.luta.trees.models.NrCanAutoMobileAuditModel;
import com.luta.trees.models.OnBoardingPostModel;
import com.luta.trees.models.PostModel;
import com.luta.trees.models.ProofPurchaseModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.RecommendationAnswerModel;
import com.luta.trees.models.RedemEcoChampRequestModel;
import com.luta.trees.models.RedemRequestModel;
import com.luta.trees.models.ReportUserModel;
import com.luta.trees.models.SurveyAnswerModel;
import com.luta.trees.models.TestDriveModel;
import com.luta.trees.models.UserCarModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.VincentricGasEvCostModel;

import java.util.ArrayList;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Url;

public interface ApiInterface {

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @DELETE
    Call<JsonElement> deleteServiceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body DeviceTokenModel deviceTokenModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body QuestionModel questionModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> serviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body AddChallengesModel addChallengesModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> signUpApiCall(@Url String url, @Body UserModel userModel, @Header("applanguage") String applanguage);
    @POST
    Call<JsonElement> signUpApiCall(@Url String url,@Header("Accesstoken") String authToken, @Body UserModel userModel, @Header("applanguage") String applanguage);


    @GET
    Call<JsonElement> getserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postServiceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @DELETE
    Call<JsonElement> deleteserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @GET
    Call<JsonElement> getStatesServiceCall(@Url String url, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body GroupModel groupModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body AutoMobileAuditModel autoMobileAuditModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body FlightModel autoMobileAuditModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body UserCarModel userCarModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body FurnaceAuditModel furnaceAuditModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body AirConditionAuditModel airConditionAuditModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> putserviceCall(@Url String url, @Header("Accesstoken") String authToken, @Body LikeModel likeModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAirConditionAudit(@Url String url, @Body AirConditionAuditModel addAirConditionAudit, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAutoMobileAuditAudit(@Url String url, @Body AutoMobileAuditModel autoMobileAuditModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postUserCar(@Url String url, @Body UserCarModel carModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postProof(@Url String url, @Body ProofPurchaseModel carModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postNrCanAutomobileAudit(@Url String url, @Body NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postFurnaceAudit(@Url String url, @Body FurnaceAuditModel furnaceAuditModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postFoodAudit(@Url String url, @Body FoodModel furnaceAuditModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postFlightAudit(@Url String url, @Body FlightModel furnaceAuditModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postInHomeConsultation(@Url String url, @Body InHomeConsultationModel inHomeConsultationModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postVincentricGasEvCost(@Url String url, @Body VincentricGasEvCostModel vincentricGasEvCostModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postRedemRequest(@Url String url, @Body RedemRequestModel redemRequestModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postRedemRequest(@Url String url, @Body RedemEcoChampRequestModel redemRequestModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postTestDrive(@Url String url, @Body TestDriveModel testDriveModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postDailyEngagement(@Url String url, @Body DailyEngagementModel dailyEngagementModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> updateDailyEngagement(@Url String url, @Body DailyEngagementModel dailyEngagementModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postDailyEngagement(@Url String url, @Body ArrayList<AverageEngagementModel> dailyEngagementModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);
    @POST
    Call<JsonElement> postSurveyAnswer(@Url String url, @Body ArrayList<SurveyAnswerModel> surveyAnswerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);
    @POST
    Call<JsonElement> postRecommendationAnswer(@Url String url, @Body RecommendationAnswerModel recommendationAnswerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> updateUser(@Url String url, @Body UserModel userModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postGroup(@Url String url, @Body GroupModel groupModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> blockUser(@Url String url, @Body BlockUserModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> flagPost(@Url String url, @Body FlagPostModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postBagde(@Url String url, @Body BadgeModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postEnbridgeCode(@Url String url, @Body ConnectWithHydroModel connectWithHydroModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postServiceCall(@Url String url, @Body Object object, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);
    @FormUrlEncoded
    @POST
    Call<JsonElement> getEnbridgeToken(
            @Url String url,
            @Header("Authorization") String authorization,
            @Field("grant_type") String grantType,
            @Field("scope") String scope
    );
    @GET
    Call<ResponseBody> getEnbrideAppInfo(
            @Header("Authorization") String authorization,
            @Url String url
    );

    @GET
    Call<JsonElement> getServiceCall(@Url String url, @Body Object object, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body PostModel postModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body ElectrificationJourneyAnswerModel electrificationJourneyAnswerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body OnBoardingPostModel onBoardingPostModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body AnswerModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body ListCommentModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postAnswer(@Url String url, @Body ReportUserModel answerModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putAnswer(@Url String url, @Header("Accesstoken") String authToken, @Body AnswerModel answerModel, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putAnswer(@Url String url, @Header("Accesstoken") String authToken, @Body ListCommentModel answerModel, @Header("applanguage") String applanguage);

    @POST
    Call<JsonElement> postMuteNotification(@Url String url, @Body MuteNotificationModel muteNotificationModel, @Header("Accesstoken") String authToken, @Header("applanguage") String applanguage);

    @PUT
    Call<JsonElement> putQuestion(@Url String url, @Header("Accesstoken") String authToken, @Body QuestionModel questionModel, @Header("applanguage") String applanguage);

    @Multipart
    @POST("user/uploadimage")
    Call<JsonElement> uploadProof(@Part MultipartBody.Part file, @Header("Accesstoken") String header, @Header("applanguage") String applanguage);

    @Multipart
    @POST("iamapi/login")
    Call<JsonElement> loginForOakVilleHydro(
            @Part MultipartBody.Part username,
            @Part MultipartBody.Part password,
            @Part MultipartBody.Part clientId
    );
}