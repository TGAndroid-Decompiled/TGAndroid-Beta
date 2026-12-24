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
public class LocationSharingService extends Service implements f38 {
    public static final int d = 0;
    public w38 a;
    public Handler b;
    public br6 c;

    public LocationSharingService() {
        j38.e().a(this, j38.M4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = sq6.f(i).M;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        rq6 rq6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = sq6.f(i).M;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((rq6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(rq6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = xo6.M0(2131748475, null);
                    h58.c();
                    w38 w38Var = new w38(context, h58.n0);
                    w38Var.F.icon = 2131231642;
                    w38Var.e(xo6.M0(2131748474, null));
                    w38Var.d(M0);
                    r38 r38Var = new r38((byte) 0);
                    r38Var.f = w38.c(M0);
                    w38Var.i(r38Var);
                    w38Var.g = activity;
                    w38Var.f(16, true);
                    w38Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), xo6.M0(2131744288, null));
                    if (!z2) {
                        w38Var.B = j;
                    }
                    new o48(context).e("live_location_paused", 6, w38Var.b());
                } catch (Throwable th) {
                    tk4.g(th, true);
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
                rq6 rq6Var = (rq6) a.get(0);
                long E0 = fi7.E0(rq6Var.h.k);
                int i = rq6Var.h.K1;
                if (km3.D(E0)) {
                    G = uwc.k(pq7.v1(i).a2(Long.valueOf(E0)), true);
                    M0 = xo6.M0(2131753918, null);
                } else {
                    TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-E0));
                    if (N0 != null) {
                        G = N0.title;
                    } else {
                        G = "";
                    }
                    M0 = xo6.M0(2131753917, null);
                }
            } else {
                G = xo6.G(a.size(), "Chats", new Object[0]);
                M0 = xo6.M0(2131753916, null);
            }
            String format = String.format(M0, xo6.M0(2131753919, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new o48(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == j38.M4 && (handler = this.b) != null) {
            handler.post(new br6(this, (byte) 1));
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
        br6 br6Var = new br6(this, (byte) 0);
        this.c = br6Var;
        handler.postDelayed(br6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new o48(a.b).b(6, null);
        j38.e().n(this, j38.M4);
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
                w38 w38Var = new w38(a.b, null);
                this.a = w38Var;
                w38Var.F.when = System.currentTimeMillis();
                w38 w38Var2 = this.a;
                w38Var2.F.icon = 2131231642;
                w38Var2.g = activity;
                h58.c();
                w38 w38Var3 = this.a;
                w38Var3.y = h58.n0;
                w38Var3.e(xo6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), xo6.M0(2131744288, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new o48(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            tk4.g(th, true);
            return 2;
        }
    }
}
