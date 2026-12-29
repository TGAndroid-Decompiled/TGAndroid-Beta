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
public class LocationSharingService extends Service implements ax7 {
    public static final int d = 0;
    public rx7 a;
    public Handler b;
    public il6 c;

    public LocationSharingService() {
        ex7.e().a(this, ex7.M4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = zk6.f(i).M;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        yk6 yk6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = zk6.f(i).M;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((yk6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(yk6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = fj6.M0(2131748475, null);
                    dz7.c();
                    rx7 rx7Var = new rx7(context, dz7.n0);
                    rx7Var.F.icon = 2131231642;
                    rx7Var.e(fj6.M0(2131748474, null));
                    rx7Var.d(M0);
                    mx7 mx7Var = new mx7((byte) 0);
                    mx7Var.f = rx7.c(M0);
                    rx7Var.i(mx7Var);
                    rx7Var.g = activity;
                    rx7Var.f(16, true);
                    rx7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), fj6.M0(2131744258, null));
                    if (!z2) {
                        rx7Var.B = j;
                    }
                    new jy7(context).e("live_location_paused", 6, rx7Var.b());
                } catch (Throwable th) {
                    ug4.g(th, true);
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
                yk6 yk6Var = (yk6) a.get(0);
                long E0 = dc7.E0(yk6Var.h.k);
                int i = yk6Var.h.K1;
                if (gj3.D(E0)) {
                    G = faf.k(mk7.w1(i).b2(Long.valueOf(E0)), true);
                    M0 = fj6.M0(2131753918, null);
                } else {
                    bxb O0 = mk7.w1(i).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = fj6.M0(2131753917, null);
                }
            } else {
                G = fj6.G(a.size(), "Chats", new Object[0]);
                M0 = fj6.M0(2131753916, null);
            }
            String format = String.format(M0, fj6.M0(2131753919, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new jy7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == ex7.M4 && (handler = this.b) != null) {
            handler.post(new il6(this, (byte) 1));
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
        il6 il6Var = new il6(this, (byte) 0);
        this.c = il6Var;
        handler.postDelayed(il6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new jy7(a.b).b(6, null);
        ex7.e().n(this, ex7.M4);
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
                rx7 rx7Var = new rx7(a.b, null);
                this.a = rx7Var;
                rx7Var.F.when = System.currentTimeMillis();
                rx7 rx7Var2 = this.a;
                rx7Var2.F.icon = 2131231642;
                rx7Var2.g = activity;
                dz7.c();
                rx7 rx7Var3 = this.a;
                rx7Var3.y = dz7.n0;
                rx7Var3.e(fj6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), fj6.M0(2131744258, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new jy7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            ug4.g(th, true);
            return 2;
        }
    }
}
