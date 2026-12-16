//package com.example.myapplication.data.api;
//
//import com.example.myapplication.data.model.CarBrand;
//import com.example.myapplication.data.model.CarImageDTO;
//import com.example.myapplication.data.model.CarImageItem;
//import com.example.myapplication.data.model.CarModel;
//import com.example.myapplication.data.model.CreateMessage;
//import com.example.myapplication.data.model.LoginRequest;
//import com.example.myapplication.data.model.MeetUpLocation;
//import com.example.myapplication.data.model.Message;
//import com.example.myapplication.data.model.MessagesType;
//import com.example.myapplication.data.model.Response;
//import com.example.myapplication.data.model.User;
//import com.example.myapplication.data.model.UserMyProfile;
//
//import java.util.List;
//
//import okhttp3.MultipartBody;
//import okhttp3.RequestBody;
//import retrofit2.Call;
//import retrofit2.http.Body;
//import retrofit2.http.GET;
//import retrofit2.http.Multipart;
//import retrofit2.http.POST;
//import retrofit2.http.Part;
//import retrofit2.http.Query;
//
//public interface ApiService {
//    @GET("api/comment-section/comments")
//    Call<List<Message>> getMessages();
//    @GET("api/comment-section/commentsType")
//    Call<List<MessagesType>> getMessagesType();
//    @GET("api/comment-section/filter-messages")
//    Call<List<Message>> filterMessagesByType(@Query("typeId") int typeId);
//    @GET("api/comment-section/responses")
//    Call<List<Response>> getAllResponses(@Query("messageId") int messageId);
//    //---
//    @POST("api/login-register/login")
//    Call<User> loginValidation(@Body LoginRequest loginRequest);
////    @POST("api/login-register/register")
////    Call<Void> register(@Body RegisterRequest registerRequest);
//    @GET("api/meetup-location/locations")
//    Call<List<MeetUpLocation>> getAllMeetUpLocations();
//    @POST("api/meetup-location/save-location")
//    Call<Void> saveMeetUpLocation(@Body MeetUpLocation meetUpLocation);
//    @POST("api/comment-section/post-response")
//    Call<Void> saveResponse(@Body Response response);
//    @POST("api/comment-section/post-comment")
//    Call<Void> saveMessage(@Body CreateMessage messageDTO);
//    @GET("api/my-profile/user")
//    Call<UserMyProfile> getUserById(@Query("userId") int userId);
//    @GET("api/my-profile/car-brands")
//    Call<List<CarBrand>> getCarBrands();
//    @GET("api/my-profile/car-models")
//    Call<List<CarModel>> getCarModels();
//    @POST("api/my-profile/post-car")
//    Call<Boolean> postCar(@Query("idUser") int idUser,@Query("idModel") int idModel);
//    @Multipart
//    @POST("api/login-register/register")
//    Call<Void> register(@Part("UserName") RequestBody userFirstName,
//                        @Part ("UserlastName") RequestBody userLastName,
//                        @Part("UserNickName")RequestBody userNickName,
//                        @Part("UserPassHash") RequestBody password,
//                        @Part MultipartBody.Part image
//    );
//
//    @Multipart
//    @POST("api/my-profile/car-images")
//    Call<Void> postCarPictures(@Part List<MultipartBody.Part> CarImage,@Part("UserId") RequestBody UserId);
//
//    @GET("api/my-profile/get-images")
//    Call<List<CarImageItem>> getAllCarImagesFromUser(@Query("userId") int userId);
//}