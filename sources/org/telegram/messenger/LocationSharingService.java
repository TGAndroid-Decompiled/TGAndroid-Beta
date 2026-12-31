package org.telegram.messenger;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
public class LocationSharingService extends Service implements ss7 {
    public static final int d = 0;
    public jt7 a;
    public Handler b;
    public rh6 c;

    public LocationSharingService() {
        ws7.e().a(this, ws7.M4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = ih6.f(i).M;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        hh6 hh6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = ih6.f(i).M;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((hh6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(hh6Var.e).getCurrentTime()) * 1000);
                }
                i2++;
                z = true;
            }
        }
        if (z) {
            if (z2 || j > 0) {
                try {
                    Context context = a.b;
                    Intent intent = new Intent(context, LaunchActivity.class);
                    intent.setAction("org.tmessages.openlocations");
                    intent.addCategory("android.intent.category.LAUNCHER");
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 167772160);
                    Intent intent2 = new Intent(context, StopLiveLocationReceiver.class);
                    String M0 = rf6.M0(2131748475, null);
                    vu7.c();
                    jt7 jt7Var = new jt7(context, vu7.n0);
                    jt7Var.F.icon = 2131231642;
                    jt7Var.e(rf6.M0(2131748474, null));
                    jt7Var.d(M0);
                    et7 et7Var = new et7((byte) 0);
                    et7Var.f = jt7.c(M0);
                    jt7Var.i(et7Var);
                    jt7Var.g = activity;
                    jt7Var.f(16, true);
                    jt7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), rf6.M0(2131744256, null));
                    if (!z2) {
                        jt7Var.B = j;
                    }
                    new bu7(context).e("live_location_paused", 6, jt7Var.b());
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        }
    }

    public final void c(boolean z) {
        String G;
        String M0;
        if (this.a != null) {
            ArrayList a = a();
            if (a.size() == 1) {
                hh6 hh6Var = (hh6) a.get(0);
                long E0 = z77.E0(hh6Var.h.k);
                int i = hh6Var.h.K1;
                if (nth.D(E0)) {
                    G = iif.k(gg7.w1(i).b2(Long.valueOf(E0)), true);
                    M0 = rf6.M0(2131753918, null);
                } else {
                    iqb O0 = gg7.w1(i).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = rf6.M0(2131753917, null);
                }
            } else {
                G = rf6.G(a.size(), "Chats", new Object[0]);
                M0 = rf6.M0(2131753916, null);
            }
            String format = String.format(M0, rf6.M0(2131753919, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new bu7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == ws7.M4 && (handler = this.b) != null) {
            handler.post(new rh6(this, (byte) 1));
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        super.onCreate();
        Handler handler = new Handler();
        this.b = handler;
        rh6 rh6Var = new rh6(this, (byte) 0);
        this.c = rh6Var;
        handler.postDelayed(rh6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new bu7(a.b).b(6, null);
        ws7.e().n(this, ws7.M4);
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (a().isEmpty()) {
            stopSelf();
            return 2;
        }
        try {
            if (this.a == null) {
                Intent intent2 = new Intent(a.b, LaunchActivity.class);
                intent2.setAction("org.tmessages.openlocations");
                intent2.addCategory("android.intent.category.LAUNCHER");
                PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                jt7 jt7Var = new jt7(a.b, null);
                this.a = jt7Var;
                jt7Var.F.when = System.currentTimeMillis();
                jt7 jt7Var2 = this.a;
                jt7Var2.F.icon = 2131231642;
                jt7Var2.g = activity;
                vu7.c();
                jt7 jt7Var3 = this.a;
                jt7Var3.y = vu7.n0;
                jt7Var3.e(rf6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), rf6.M0(2131744256, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new bu7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            qe4.g(th, true);
            return 2;
        }
    }
}
