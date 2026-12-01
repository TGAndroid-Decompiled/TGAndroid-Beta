package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
public final class y25 extends z25 {
    public static final Object d = new Object();
    public static final y25 e = new Object();
    public oc4 c;

    public static AlertDialog e(Activity activity, int i, cdd cddVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843529, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(ycd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = ycd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, cddVar);
        }
        String a = ycd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", mm9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof jr4) {
                ks4 u = ((jr4) activity).u();
                skb skbVar = new skb();
                w1f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                skbVar.B0 = alertDialog;
                skbVar.C0 = onCancelListener;
                skbVar.y0 = false;
                skbVar.z0 = true;
                u.getClass();
                ud0 ud0Var = new ud0(u);
                ud0Var.o = true;
                ud0Var.f(0, skbVar, str);
                ud0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        w1f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.a = alertDialog;
        dialogFragment.b = onCancelListener;
        dialogFragment.show(fragmentManager, str);
    }

    @Override
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override
    public final int b(Context context) {
        return super.c(context, z25.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new cdd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, j66 j66Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new cdd(super.a(i, activity, "d"), j66Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", of4.o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ucd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = ycd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = ycd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = ycd.b(context, i);
            } else {
                e2 = ycd.e(context, "common_google_play_services_resolution_required_text", ycd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            w1f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            as7 as7Var = new as7(context, null);
            as7Var.t = true;
            as7Var.f(16, true);
            as7Var.e = as7.c(a);
            vr7 vr7Var = new vr7((byte) 0);
            vr7Var.f = as7.c(e2);
            as7Var.i(vr7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = aoe.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                aoe.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                as7Var.F.icon = i3;
                as7Var.j = 2;
                if (aoe.a(context)) {
                    as7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    as7Var.g = pendingIntent;
                }
            } else {
                as7Var.F.icon = 17301642;
                as7Var.k(resources.getString(2131689566));
                as7Var.F.when = System.currentTimeMillis();
                as7Var.g = pendingIntent;
                as7Var.d(e2);
            }
            if (p1f.a()) {
                w1f.k(p1f.a());
                synchronized (d) {
                }
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(2131689565);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
                as7Var.y = "com.google.android.gms.availability";
            }
            Notification b = as7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                s35.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
