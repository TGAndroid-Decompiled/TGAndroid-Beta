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
public final class zb5 extends ac5 {
    public static final Object d = new Object();
    public static final zb5 e = new Object();
    public fj4 c;

    public static AlertDialog e(Activity activity, int i, eud eudVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(aud.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = aud.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, eudVar);
        }
        String a = aud.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", bxb.i(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof fy4) {
                gz4 s = ((fy4) activity).s();
                syb sybVar = new syb();
                rjf.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                sybVar.E0 = alertDialog;
                sybVar.F0 = onCancelListener;
                sybVar.B0 = false;
                sybVar.C0 = true;
                s.getClass();
                eg0 eg0Var = new eg0(s);
                eg0Var.o = true;
                eg0Var.f(0, sybVar, str);
                eg0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        rjf.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, ac5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new eud(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ig6 ig6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new eud(super.a(i, activity, "d"), ig6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", pl4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new wtd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = aud.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = aud.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = aud.b(context, i);
            } else {
                e2 = aud.e(context, "common_google_play_services_resolution_required_text", aud.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            rjf.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            i38 i38Var = new i38(context, null);
            i38Var.t = true;
            i38Var.f(16, true);
            i38Var.e = i38.c(a);
            d38 d38Var = new d38((byte) 0);
            d38Var.f = i38.c(e2);
            i38Var.i(d38Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = q5f.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                q5f.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                i38Var.F.icon = i3;
                i38Var.j = 2;
                if (q5f.a(context)) {
                    i38Var.a(2131231015, pendingIntent, resources.getString(2131689574));
                } else {
                    i38Var.g = pendingIntent;
                }
            } else {
                i38Var.F.icon = 17301642;
                i38Var.k(resources.getString(2131689566));
                i38Var.F.when = System.currentTimeMillis();
                i38Var.g = pendingIntent;
                i38Var.d(e2);
            }
            if (njf.a()) {
                rjf.k(njf.a());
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
                i38Var.y = "com.google.android.gms.availability";
            }
            Notification b = i38Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                uc5.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
