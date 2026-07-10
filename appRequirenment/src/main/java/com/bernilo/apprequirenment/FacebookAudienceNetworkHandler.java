package com.bernilo.apprequirenment;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.widget.Toast;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;

import java.util.function.Function;

public class FacebookAudienceNetworkHandler{

    private static FacebookAudienceNetworkHandler facebookAudienceNetworkHandler;
    private Context context;

    public FacebookAudienceNetworkHandler(Context context) {
        this.context = context;
    }

    //singleton designPattern
    public static FacebookAudienceNetworkHandler getInstance(Context context) {
        return facebookAudienceNetworkHandler == null ? new FacebookAudienceNetworkHandler(context):facebookAudienceNetworkHandler;
    }


    //initializer for advertises
    public static void initAdvertise(Context context) {
        if (!AudienceNetworkAds.isInitialized(context)) {
            AudienceNetworkAds
                    .buildInitSettings(context)
                    .withInitListener(new InitListenerImplemented())
                    .initialize();
        }
    }

    //main method for playing RewardVideo
    public void playRewardVideo(String placementID) {
        RewardedVideoAd rewardedVideoAd = new RewardedVideoAd(context,placementID);
        rewardedVideoAd
                .loadAd(
                        rewardedVideoAd.buildLoadAdConfig()
                                .withAdListener(new RewardVideoListener())
                                .build()
                );

        //show video
        showRewardVideo(rewardedVideoAd);
    }

    public void playInterstitial(String placementId) {
        InterstitialAd interstitialAd = new InterstitialAd(context,placementId);
        interstitialAd.loadAd(
                interstitialAd.buildLoadAdConfig()
                .withAdListener(new InterstitialListener())
                .build()
        );

        //show interstitial
        showInterstitial(interstitialAd);
    }


    public void playBannerAds(Function function) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            function.apply(null);
        }
    }


    //this method shown the video to user : called in playRewardVideo
    private void showRewardVideo(RewardedVideoAd rewardedVideoAd) {
        new Handler().postDelayed(() -> {
            // Check if rewardedVideoAd has been loaded successfully
            if (rewardedVideoAd == null || !rewardedVideoAd.isAdLoaded()) {
                showRewardVideo(rewardedVideoAd);
            }
            // Check if ad is already expired or invalidated, and do not show ad if that is the case. You will not get paid to show an invalidated ad.
            if (rewardedVideoAd.isAdInvalidated()) {
                showRewardVideo(rewardedVideoAd);
            }
            rewardedVideoAd.show();
        }, 1500);

    }

    //this method show the interstitial : called in playInterstitial
    private void showInterstitial(InterstitialAd interstitialAd) {
        new Handler().postDelayed(() -> {

            if (interstitialAd == null || !interstitialAd.isAdLoaded())
                showInterstitial(interstitialAd);
            if (interstitialAd.isAdLoaded())
                showInterstitial(interstitialAd);

            interstitialAd.show();
        },1500);
    }


    //this class has listeners for RewardVideo
    private class RewardVideoListener implements RewardedVideoAdListener {

        @Override
        public void onRewardedVideoCompleted() {

        }

        @Override
        public void onRewardedVideoClosed() {

        }

        @Override
        public void onError(Ad ad, AdError adError) {
            Toast.makeText(context, "there is an error ...", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onAdLoaded(Ad ad) {

        }

        @Override
        public void onAdClicked(Ad ad) {
            ad.loadAd();
        }

        @Override
        public void onLoggingImpression(Ad ad) {

        }
    }

    //this class has listeners for Interstitial
    private class InterstitialListener implements InterstitialAdListener {

        @Override
        public void onInterstitialDisplayed(Ad ad) {
        }

        @Override
        public void onInterstitialDismissed(Ad ad) {

        }

        @Override
        public void onError(Ad ad, AdError adError) {
            Toast.makeText(context, "there is an error ...", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onAdLoaded(Ad ad) {
        }

        @Override
        public void onAdClicked(Ad ad) {
            ad.loadAd();
        }

        @Override
        public void onLoggingImpression(Ad ad) {

        }
    }

    //this class has listeners for AudienceNetworkAds.InitListener
    private static class InitListenerImplemented implements AudienceNetworkAds.InitListener{

        @Override
        public void onInitialized(AudienceNetworkAds.InitResult initResult) {

        }
    }


}
