package com.bernilo.apprequirenment;

import android.app.Activity;
import android.content.IntentSender;
import android.widget.Toast;

import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.play.core.tasks.Task;

public class InAppUpdateHandler {

    private final int REQUEST_CODE_UPDATE_FLEXIBLE  = 34;
    private final int REQUEST_CODE_UPDATE_IMMEDIATE = 79;

    //we need AppUpdateManager to get update info
    private AppUpdateManager appUpdateManager;

    private Activity activity;
    private static InAppUpdateHandler inAppUpdate;

    private InAppUpdateHandler(Activity activity) {
        this.activity = activity;
    }

    //do design pattern singleton
    public static InAppUpdateHandler getInstance(Activity activity) {
        return inAppUpdate == null ? new InAppUpdateHandler(activity):inAppUpdate;
    }

    //this method do all of in app update : Main method to in app update
    public void inAppUpdate() {
        appUpdateManager = AppUpdateManagerFactory.create(activity);

        //checking the update : checking that is any update available of not
        checkingForUpdateAndUpdateApp();

    }

    private void checkingForUpdateAndUpdateApp() {
        Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();
        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            //update is available
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE) {

                if (appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                    try {
                        appUpdateManager.startUpdateFlowForResult(appUpdateInfo, AppUpdateType.FLEXIBLE, activity, REQUEST_CODE_UPDATE_FLEXIBLE);
                    } catch (IntentSender.SendIntentException e) {
                        Toast.makeText(activity, "error while updates ", Toast.LENGTH_SHORT).show();
                    }

                }else if (appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                    try {
                        appUpdateManager.startUpdateFlowForResult(appUpdateInfo,AppUpdateType.IMMEDIATE,activity,REQUEST_CODE_UPDATE_IMMEDIATE);
                    } catch (IntentSender.SendIntentException e) {
                        Toast.makeText(activity, "error while updates", Toast.LENGTH_SHORT).show();
                    }
                }

            }
        });

    }


}
