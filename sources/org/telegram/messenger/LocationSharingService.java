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
public class LocationSharingService extends Service implements kr7 {
    public static final int d = 0;
    public bs7 a;
    public Handler b;
    public xg6 c;

    public LocationSharingService() {
        or7.e().a(this, or7.G4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = og6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        ng6 ng6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = og6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((ng6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(ng6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = ue6.M0(2131748582, null);
                    pt7.c();
                    bs7 bs7Var = new bs7(context, pt7.k0);
                    bs7Var.F.icon = 2131231639;
                    bs7Var.e(ue6.M0(2131748581, null));
                    bs7Var.d(M0);
                    wr7 wr7Var = new wr7((byte) 0);
                    wr7Var.f = bs7.c(M0);
                    bs7Var.i(wr7Var);
                    bs7Var.g = activity;
                    bs7Var.f(16, true);
                    bs7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), ue6.M0(2131744482, null));
                    if (!z2) {
                        bs7Var.B = j;
                    }
                    new ts7(context).e("live_location_paused", 6, bs7Var.b());
                } catch (Throwable th) {
                    zd4.g(th, true);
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
                ng6 ng6Var = (ng6) a.get(0);
                long B0 = z77.B0(ng6Var.h.k);
                int i = ng6Var.h.K1;
                if (bh3.D(B0)) {
                    G = rgc.k(fg7.s1(i).X1(Long.valueOf(B0)), true);
                    M0 = ue6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(-B0));
                    if (M02 != null) {
                        G = M02.title;
                    } else {
                        G = "";
                    }
                    M0 = ue6.M0(2131753949, null);
                }
            } else {
                G = ue6.G(a.size(), "Chats", new Object[0]);
                M0 = ue6.M0(2131753948, null);
            }
            String format = String.format(M0, ue6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new ts7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == or7.G4 && (handler = this.b) != null) {
            handler.post(new xg6(this, (byte) 1));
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
        xg6 xg6Var = new xg6(this, (byte) 0);
        this.c = xg6Var;
        handler.postDelayed(xg6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new ts7(a.b).b(6, null);
        or7.e().n(this, or7.G4);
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
                bs7 bs7Var = new bs7(a.b, null);
                this.a = bs7Var;
                bs7Var.F.when = System.currentTimeMillis();
                bs7 bs7Var2 = this.a;
                bs7Var2.F.icon = 2131231639;
                bs7Var2.g = activity;
                pt7.c();
                bs7 bs7Var3 = this.a;
                bs7Var3.y = pt7.k0;
                bs7Var3.e(ue6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), ue6.M0(2131744482, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new ts7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            zd4.g(th, true);
            return 2;
        }
    }
}
