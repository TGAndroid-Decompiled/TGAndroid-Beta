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
public final class x25 extends y25 {
    public static final Object d = new Object();
    public static final x25 e = new Object();
    public nc4 c;

    public static AlertDialog e(Activity activity, int i, ddd dddVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(zcd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = zcd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, dddVar);
        }
        String a = zcd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", nm9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ir4) {
                js4 u = ((ir4) activity).u();
                tkb tkbVar = new tkb();
                x1f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                tkbVar.B0 = alertDialog;
                tkbVar.C0 = onCancelListener;
                tkbVar.y0 = false;
                tkbVar.z0 = true;
                u.getClass();
                ud0 ud0Var = new ud0(u);
                ud0Var.o = true;
                ud0Var.f(0, tkbVar, str);
                ud0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        x1f.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, y25.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new ddd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, i66 i66Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new ddd(super.a(i, activity, "d"), i66Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", nf4.o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new vcd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = zcd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = zcd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = zcd.b(context, i);
            } else {
                e2 = zcd.e(context, "common_google_play_services_resolution_required_text", zcd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            x1f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            bs7 bs7Var = new bs7(context, null);
            bs7Var.t = true;
            bs7Var.f(16, true);
            bs7Var.e = bs7.c(a);
            wr7 wr7Var = new wr7((byte) 0);
            wr7Var.f = bs7.c(e2);
            bs7Var.i(wr7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = boe.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                boe.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                bs7Var.F.icon = i3;
                bs7Var.j = 2;
                if (boe.a(context)) {
                    bs7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    bs7Var.g = pendingIntent;
                }
            } else {
                bs7Var.F.icon = 17301642;
                bs7Var.k(resources.getString(2131689566));
                bs7Var.F.when = System.currentTimeMillis();
                bs7Var.g = pendingIntent;
                bs7Var.d(e2);
            }
            if (q1f.a()) {
                x1f.k(q1f.a());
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
                bs7Var.y = "com.google.android.gms.availability";
            }
            Notification b = bs7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                r35.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
