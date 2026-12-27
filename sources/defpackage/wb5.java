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
public final class wb5 extends xb5 {
    public static final Object d = new Object();
    public static final wb5 e = new Object();
    public aj4 c;

    public static AlertDialog e(Activity activity, int i, tef tefVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(pef.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = pef.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, tefVar);
        }
        String a = pef.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", ayb.i(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof by4) {
                cz4 t = ((by4) activity).t();
                szb szbVar = new szb();
                g4h.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                szbVar.E0 = alertDialog;
                szbVar.F0 = onCancelListener;
                szbVar.B0 = false;
                szbVar.C0 = true;
                t.getClass();
                cg0 cg0Var = new cg0(t);
                cg0Var.o = true;
                cg0Var.f(0, szbVar, str);
                cg0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        g4h.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, xb5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new tef(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, dg6 dg6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new tef(super.a(i, activity, "d"), dg6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", kl4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new lef(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = pef.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = pef.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = pef.b(context, i);
            } else {
                e2 = pef.e(context, "common_google_play_services_resolution_required_text", pef.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            g4h.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            r38 r38Var = new r38(context, null);
            r38Var.t = true;
            r38Var.f(16, true);
            r38Var.e = r38.c(a);
            m38 m38Var = new m38((byte) 0);
            m38Var.f = r38.c(e2);
            r38Var.i(m38Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = fqg.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                fqg.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                r38Var.F.icon = i3;
                r38Var.j = 2;
                if (fqg.a(context)) {
                    r38Var.a(2131231015, pendingIntent, resources.getString(2131689574));
                } else {
                    r38Var.g = pendingIntent;
                }
            } else {
                r38Var.F.icon = 17301642;
                r38Var.k(resources.getString(2131689566));
                r38Var.F.when = System.currentTimeMillis();
                r38Var.g = pendingIntent;
                r38Var.d(e2);
            }
            if (c4h.a()) {
                g4h.k(c4h.a());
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
                r38Var.y = "com.google.android.gms.availability";
            }
            Notification b = r38Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                rc5.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
