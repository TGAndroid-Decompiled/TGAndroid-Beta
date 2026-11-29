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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public class LocationSharingService extends Service implements kp7 {
    public static final int d = 0;
    public bq7 a;
    public Handler b;
    public qf6 c;

    public LocationSharingService() {
        op7.e().a(this, op7.G4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = hf6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        gf6 gf6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = hf6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((gf6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(gf6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = nd6.M0(2131748561, null);
                    nr7.c();
                    bq7 bq7Var = new bq7(context, nr7.k0);
                    bq7Var.F.icon = 2131231637;
                    bq7Var.e(nd6.M0(2131748560, null));
                    bq7Var.d(M0);
                    wp7 wp7Var = new wp7((byte) 0);
                    wp7Var.f = bq7.c(M0);
                    bq7Var.i(wp7Var);
                    bq7Var.g = activity;
                    bq7Var.f(16, true);
                    bq7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), nd6.M0(2131744463, null));
                    if (!z2) {
                        bq7Var.B = j;
                    }
                    new tq7(context).e("live_location_paused", 6, bq7Var.b());
                } catch (Throwable th) {
                    fd4.g(th, true);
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
                gf6 gf6Var = (gf6) a.get(0);
                long B0 = s67.B0(gf6Var.h.k);
                int i = gf6Var.h.K1;
                if (fh3.D(B0)) {
                    G = nec.k(ye7.t1(i).Y1(Long.valueOf(B0)), true);
                    M0 = nd6.M0(2131753926, null);
                } else {
                    TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-B0));
                    if (N0 != null) {
                        G = N0.title;
                    } else {
                        G = "";
                    }
                    M0 = nd6.M0(2131753925, null);
                }
            } else {
                G = nd6.G(a.size(), "Chats", new Object[0]);
                M0 = nd6.M0(2131753924, null);
            }
            String format = String.format(M0, nd6.M0(2131753927, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new tq7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == op7.G4 && (handler = this.b) != null) {
            handler.post(new qf6(this, (byte) 1));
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
        qf6 qf6Var = new qf6(this, (byte) 0);
        this.c = qf6Var;
        handler.postDelayed(qf6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new tq7(a.b).b(6, null);
        op7.e().n(this, op7.G4);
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
                bq7 bq7Var = new bq7(a.b, null);
                this.a = bq7Var;
                bq7Var.F.when = System.currentTimeMillis();
                bq7 bq7Var2 = this.a;
                bq7Var2.F.icon = 2131231637;
                bq7Var2.g = activity;
                nr7.c();
                bq7 bq7Var3 = this.a;
                bq7Var3.y = nr7.k0;
                bq7Var3.e(nd6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), nd6.M0(2131744463, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new tq7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            fd4.g(th, true);
            return 2;
        }
    }
}
