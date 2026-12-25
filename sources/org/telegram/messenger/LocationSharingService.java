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
public class LocationSharingService extends Service implements r28 {
    public static final int d = 0;
    public i38 a;
    public Handler b;
    public yq6 c;

    public LocationSharingService() {
        v28.e().a(this, v28.M4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = pq6.f(i).M;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        oq6 oq6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = pq6.f(i).M;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((oq6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(oq6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = uo6.M0(2131748478, null);
                    t48.c();
                    i38 i38Var = new i38(context, t48.n0);
                    i38Var.F.icon = 2131231642;
                    i38Var.e(uo6.M0(2131748477, null));
                    i38Var.d(M0);
                    d38 d38Var = new d38((byte) 0);
                    d38Var.f = i38.c(M0);
                    i38Var.i(d38Var);
                    i38Var.g = activity;
                    i38Var.f(16, true);
                    i38Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), uo6.M0(2131744291, null));
                    if (!z2) {
                        i38Var.B = j;
                    }
                    new a48(context).e("live_location_paused", 6, i38Var.b());
                } catch (Throwable th) {
                    rk4.g(th, true);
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
                oq6 oq6Var = (oq6) a.get(0);
                long E0 = qh7.E0(oq6Var.h.k);
                int i = oq6Var.h.K1;
                if (im3.D(E0)) {
                    G = lvc.k(cq7.w1(i).b2(Long.valueOf(E0)), true);
                    M0 = uo6.M0(2131753918, null);
                } else {
                    TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = uo6.M0(2131753917, null);
                }
            } else {
                G = uo6.G(a.size(), "Chats", new Object[0]);
                M0 = uo6.M0(2131753916, null);
            }
            String format = String.format(M0, uo6.M0(2131753919, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new a48(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == v28.M4 && (handler = this.b) != null) {
            handler.post(new yq6(this, (byte) 1));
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
        yq6 yq6Var = new yq6(this, (byte) 0);
        this.c = yq6Var;
        handler.postDelayed(yq6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new a48(a.b).b(6, null);
        v28.e().n(this, v28.M4);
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
                i38 i38Var = new i38(a.b, null);
                this.a = i38Var;
                i38Var.F.when = System.currentTimeMillis();
                i38 i38Var2 = this.a;
                i38Var2.F.icon = 2131231642;
                i38Var2.g = activity;
                t48.c();
                i38 i38Var3 = this.a;
                i38Var3.y = t48.n0;
                i38Var3.e(uo6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), uo6.M0(2131744291, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new a48(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            rk4.g(th, true);
            return 2;
        }
    }
}
