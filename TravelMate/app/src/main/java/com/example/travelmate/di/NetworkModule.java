package com.example.travelmate.di;

import com.example.travelmate.data.TravelApi;
import javax.inject.Singleton;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class NetworkModule {

    // 👉 សម្រាប់ Emulator ប្រើ: 10.0.2.2
    // 👉 សម្រាប់ទូរស័ព្ទពិត ប្រើ IP WiFi: (ឧ. 192.168.1.5)
    private static final String BASE_URL = "http://10.0.2.2/travelmate_api/";

    @Provides
    @Singleton
    public static Retrofit provideRetrofit() {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Provides
    @Singleton
    public static TravelApi provideTravelApi(Retrofit retrofit) {
        return retrofit.create(TravelApi.class);
    }
}