package com.luta.trees.firebase;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.luta.trees.R;
import com.luta.trees.activities.Splash;

import static androidx.core.app.NotificationCompat.DEFAULT_SOUND;
import static androidx.core.app.NotificationCompat.DEFAULT_VIBRATE;

import java.util.Objects;
import java.util.Random;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    @Override
    public void onNewToken(@NonNull String s) {
        super.onNewToken(s);
    }

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        if (remoteMessage.getData().isEmpty()) return;

        sendNotification(getString(R.string.app_name),
                remoteMessage.getData().get("body"),
                remoteMessage.getData().get("notification_type"),
                remoteMessage.getData().get("notification_id"),
                remoteMessage.getData().get("alert_id"));
    }

    private void sendNotification(String title, String messageBody, String notificationType, String notification_id,
                                  String alert_id) {
        Intent intent = new Intent(this, Splash.class);
        intent.putExtra("fromNotification", true);
        intent.putExtra("notifyType", isQuestion(notificationType));
        intent.putExtra("isChallenge", isChallenge(notificationType));
        intent.putExtra("notification_id", notification_id);
        intent.putExtra("alert_id", alert_id);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this,
                Math.abs(new Random().nextInt()) /* Request code */, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, getString(R.string.app_name));
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        notificationBuilder.setSmallIcon(getNotificationIcon(notificationBuilder))
                .setContentText(messageBody)
                .setAutoCancel(true)
                .setNumber(1)
                .setBadgeIconType(NotificationCompat.BADGE_ICON_SMALL)
                .setSound(defaultSoundUri)
                .setDefaults(DEFAULT_SOUND | DEFAULT_VIBRATE)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent);

        if (title != null && title.contains("New message from")) {
            notificationBuilder.setContentTitle(title);
        }

        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel notificationChannel = new NotificationChannel(getString(R.string.app_name), getString(R.string.app_name),
                    NotificationManager.IMPORTANCE_HIGH);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
                notificationManager.notify(0 /* ID of notification */, notificationBuilder.build());
            }
        } else {
            if (notificationManager != null) {
                notificationManager.notify(0 /* ID of notification */, notificationBuilder.build());
            }
        }
    }

    private int getNotificationIcon(NotificationCompat.Builder notificationBuilder) {
        notificationBuilder.setColor(getResources().getColor(R.color.notificationColor));
        return R.drawable.app_logo_new;
    }

    private boolean isQuestion(String nType) {
        if (nType != null) {
            return nType.equalsIgnoreCase("9") ||
                    nType.equalsIgnoreCase("10") ||
                    nType.equalsIgnoreCase("11") ||
                    nType.equalsIgnoreCase("12") ||
                    nType.equalsIgnoreCase("16") ||
                    nType.equalsIgnoreCase("36") ||
                    nType.equalsIgnoreCase("37") ;
        }
        return false;
    }

    private boolean isChallenge(String nType){
        if(nType == null) return false;
        return nType.equalsIgnoreCase("36") ||  nType.equalsIgnoreCase("37");
    }
}