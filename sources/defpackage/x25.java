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

    public static AlertDialog e(Activity activity, int i, zcd zcdVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(vcd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = vcd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, zcdVar);
        }
        String a = vcd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", jm9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ir4) {
                js4 u = ((ir4) activity).u();
                pkb pkbVar = new pkb();
                t1f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                pkbVar.B0 = alertDialog;
                pkbVar.C0 = onCancelListener;
                pkbVar.y0 = false;
                pkbVar.z0 = true;
                u.getClass();
                ud0 ud0Var = new ud0(u);
                ud0Var.o = true;
                ud0Var.f(0, pkbVar, str);
                ud0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        t1f.i(alertDialog, "Cannot display null dialog");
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
        AlertDialog e2 = e(googleApiActivity, i, new zcd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, i66 i66Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new zcd(super.a(i, activity, "d"), i66Var, (byte) 1), onCancelListener);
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
            new rcd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = vcd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = vcd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = vcd.b(context, i);
            } else {
                e2 = vcd.e(context, "common_google_play_services_resolution_required_text", vcd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            t1f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            xr7 xr7Var = new xr7(context, null);
            xr7Var.t = true;
            xr7Var.f(16, true);
            xr7Var.e = xr7.c(a);
            sr7 sr7Var = new sr7((byte) 0);
            sr7Var.f = xr7.c(e2);
            xr7Var.i(sr7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = xne.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                xne.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                xr7Var.F.icon = i3;
                xr7Var.j = 2;
                if (xne.a(context)) {
                    xr7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    xr7Var.g = pendingIntent;
                }
            } else {
                xr7Var.F.icon = 17301642;
                xr7Var.k(resources.getString(2131689566));
                xr7Var.F.when = System.currentTimeMillis();
                xr7Var.g = pendingIntent;
                xr7Var.d(e2);
            }
            if (m1f.a()) {
                t1f.k(m1f.a());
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
                xr7Var.y = "com.google.android.gms.availability";
            }
            Notification b = xr7Var.b();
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
