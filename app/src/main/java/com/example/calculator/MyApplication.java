package com.example.calculator;

import android.app.Application;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;

import java.util.Arrays;
import java.util.List;

public class MyApplication extends Application {


    @Override
    public void onCreate() {
        super.onCreate();
        initializeAD();
    }

    private void initializeAD() {
        //initialize Mobile Advertise
        MobileAds.initialize(this);

        //put test device for testing advertise
        List<String> testDeviceIds = Arrays.asList("62d6891b-af6b-4887-9622-f34a2e7ef63e");
        RequestConfiguration configuration =
                new RequestConfiguration.Builder().setTestDeviceIds(testDeviceIds).build();
        MobileAds.setRequestConfiguration(configuration);

    }

}