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
public class LocationSharingService extends Service implements tw7 {
    public static final int d = 0;
    public kx7 a;
    public Handler b;
    public zk6 c;

    public LocationSharingService() {
        xw7.e().a(this, xw7.L4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = qk6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        pk6 pk6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = qk6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((pk6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(pk6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = wi6.M0(2131748508, null);
                    vy7.c();
                    kx7 kx7Var = new kx7(context, vy7.k0);
                    kx7Var.F.icon = 2131231641;
                    kx7Var.e(wi6.M0(2131748507, null));
                    kx7Var.d(M0);
                    fx7 fx7Var = new fx7((byte) 0);
                    fx7Var.f = kx7.c(M0);
                    kx7Var.i(fx7Var);
                    kx7Var.g = activity;
                    kx7Var.f(16, true);
                    kx7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), wi6.M0(2131744319, null));
                    if (!z2) {
                        kx7Var.B = j;
                    }
                    new cy7(context).e("live_location_paused", 6, kx7Var.b());
                } catch (Throwable th) {
                    zf4.g(th, true);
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
                pk6 pk6Var = (pk6) a.get(0);
                long E0 = fc7.E0(pk6Var.h.k);
                int i = pk6Var.h.K1;
                if (qi3.D(E0)) {
                    G = moc.k(pk7.u1(i).Z1(Long.valueOf(E0)), true);
                    M0 = wi6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-E0));
                    if (M02 != null) {
                        G = M02.title;
                    } else {
                        G = "";
                    }
                    M0 = wi6.M0(2131753949, null);
                }
            } else {
                G = wi6.G(a.size(), "Chats", new Object[0]);
                M0 = wi6.M0(2131753948, null);
            }
            String format = String.format(M0, wi6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new cy7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == xw7.L4 && (handler = this.b) != null) {
            handler.post(new zk6(this, (byte) 1));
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
        zk6 zk6Var = new zk6(this, (byte) 0);
        this.c = zk6Var;
        handler.postDelayed(zk6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new cy7(a.b).b(6, null);
        xw7.e().n(this, xw7.L4);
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
                kx7 kx7Var = new kx7(a.b, null);
                this.a = kx7Var;
                kx7Var.F.when = System.currentTimeMillis();
                kx7 kx7Var2 = this.a;
                kx7Var2.F.icon = 2131231641;
                kx7Var2.g = activity;
                vy7.c();
                kx7 kx7Var3 = this.a;
                kx7Var3.y = vy7.k0;
                kx7Var3.e(wi6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), wi6.M0(2131744319, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new cy7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            zf4.g(th, true);
            return 2;
        }
    }
}
